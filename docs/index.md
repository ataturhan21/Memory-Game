# Memory Game: recorded run

A desktop card game: find 6 pairs on 12 cards within 15 turns.

![The game window](https://github.com/ataturhan21/Memory-Game/raw/main/screenshot.png)

This is the real output of 1 command, `./start.sh --check`. It plays 2 whole games with the same click code as the window, but without a display. The cards are shuffled, so the card numbers differ in each run.

```text
PASS: restart during match, restart during mismatch, mismatch, match
Game 1: find every pair
  cards  1 and 11: match    Turns: 1/15, pairs found: 1
  cards  2 and  3: match    Turns: 2/15, pairs found: 2
  cards  4 and 10: match    Turns: 3/15, pairs found: 3
  cards  5 and  6: match    Turns: 4/15, pairs found: 4
  cards  7 and 12: match    Turns: 5/15, pairs found: 5
  cards  8 and  9: match    Turns: 6/15, pairs found: 6
Game 2: never find a pair
  cards  1 and  2: no match Turns: 1/15, pairs found: 0
  cards  1 and  2: no match Turns: 2/15, pairs found: 0
  cards  1 and  2: no match Turns: 3/15, pairs found: 0
  cards  1 and  2: no match Turns: 4/15, pairs found: 0
  cards  1 and  2: no match Turns: 5/15, pairs found: 0
  cards  1 and  2: no match Turns: 6/15, pairs found: 0
  cards  1 and  2: no match Turns: 7/15, pairs found: 0
  cards  1 and  2: no match Turns: 8/15, pairs found: 0
  cards  1 and  2: no match Turns: 9/15, pairs found: 0
  cards  1 and  2: no match Turns: 10/15, pairs found: 0
  cards  1 and  2: no match Turns: 11/15, pairs found: 0
  cards  1 and  2: no match Turns: 12/15, pairs found: 0
  cards  1 and  2: no match Turns: 13/15, pairs found: 0
  cards  1 and  2: no match Turns: 14/15, pairs found: 0
  cards  1 and  2: no match Turns: 15/15, pairs found: 0
  a click after turn 15 does nothing
OK: 1 game won in 6 turns and 1 game stopped after 15 turns
```

## Play it yourself

```bash
git clone https://github.com/ataturhan21/Memory-Game.git
cd Memory-Game
./start.sh
```

The game opens in its own window. It needs a [JDK, version 17 or later](https://adoptium.net/temurin/releases/?version=17), and no other libraries. It is a desktop program, so it cannot run in this page.

[What is proven, and what is not](what-is-proven.md) · [Source code](https://github.com/ataturhan21/Memory-Game)
