import java.awt.HeadlessException;
import java.awt.event.MouseEvent;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

/** Plays 2 whole games through the real click handler, without a display. */
public class FullGameTest {
    private static MemoryGame game;
    private static JLabel[] cards;
    private static JLabel turnsLabel;

    public static void main(String[] args) throws Exception {
        // Without a display the closing message cannot open; every other error must stop the test.
        Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
            if (!(error instanceof HeadlessException)) {
                error.printStackTrace();
                System.exit(1);
            }
        });

        deal();
        System.out.println("Game 1: find every pair");
        for (int first = 0; first < cards.length; first++) {
            if (!icon(first).getIsDone()) {
                turn(first, partner(first, true));
            }
        }
        check(game.getPairsFound() == 6 && game.getTurns() == 6, "6 pairs must be found in 6 turns");
        for (int index = 0; index < cards.length; index++) {
            check(icon(index).getIsDone(), "every card must stay open");
        }

        deal();
        System.out.println("Game 2: never find a pair");
        for (int turn = 0; turn < 15; turn++) {
            turn(0, partner(0, false));
        }
        check(game.getTurns() == 15 && game.getPairsFound() == 0, "15 turns must be used");
        click(0);
        check(!icon(0).getIsFlipped(), "a click after turn 15 must do nothing");
        System.out.println("  a click after turn 15 does nothing");

        System.out.println("OK: 1 game won in 6 turns and 1 game stopped after 15 turns");
        System.exit(0);
    }

    private static void deal() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            game = new MemoryGame();
            turnsLabel = new JLabel(game.getTurnsText());
            cards = new JLabel[12];
            GameActions actions = new GameActions();
            for (int i = 0; i < cards.length; i++) {
                cards[i] = new JLabel(game.getCustomIcon(i).getDefaultIconImage());
                cards[i].putClientProperty("customIcon", game.getCustomIcon(i));
                actions.addMouseListener(cards[i], game, turnsLabel);
            }
        });
    }

    private static CustomIcon icon(int index) {
        return (CustomIcon) cards[index].getClientProperty("customIcon");
    }

    private static int partner(int first, boolean same) {
        for (int i = 0; i < cards.length; i++) {
            if (i != first && same == icon(i).getFlippedIconPath().equals(icon(first).getFlippedIconPath())) {
                return i;
            }
        }
        throw new AssertionError("no partner for card " + (first + 1));
    }

    private static void turn(int first, int second) throws Exception {
        int before = game.getTurns();
        click(first);
        click(second);
        long end = System.nanoTime() + 5_000_000_000L;
        while (game.getTurns() == before) {
            check(System.nanoTime() < end, "a turn must end within 5 seconds");
            Thread.sleep(20);
            SwingUtilities.invokeAndWait(() -> { });
        }
        System.out.printf("  cards %2d and %2d: %-8s %s, pairs found: %d%n", first + 1, second + 1,
            icon(first).getIsDone() ? "match" : "no match", turnsLabel.getText(), game.getPairsFound());
    }

    private static void click(int index) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            MouseEvent event = new MouseEvent(cards[index], MouseEvent.MOUSE_CLICKED, 0, 0, 1, 1, 1, false);
            for (var listener : cards[index].getMouseListeners()) {
                listener.mouseClicked(event);
            }
        });
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            System.err.println("FAILED: " + message);
            System.exit(1);
        }
    }
}
