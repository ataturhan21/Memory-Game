# Memory Game in Java Swing and AWT

**Live demo:** https://ataturhan21.github.io/Memory-Game/ (a recorded run; the game itself is a desktop program)

Each claim and its proof: [What is proven](docs/what-is-proven.md).

[![Memory game tests](https://github.com/ataturhan21/Memory-Game/actions/workflows/java-tests.yml/badge.svg)](https://github.com/ataturhan21/Memory-Game/actions/workflows/java-tests.yml)

A desktop card-matching game built with Java Swing and AWT. Match 6 pairs on a 12-card board within 15 turns, or start a new game.

![Memory Game Screenshot](screenshot.png)

## Requirements

- A JDK, version 17 or later, with `java` and `javac` available on your PATH.
- A graphical desktop session. Swing needs a display; a headless terminal alone cannot show the game.
- No external Java libraries are required.

## Run locally

```bash
git clone https://github.com/ataturhan21/Memory-Game.git
cd Memory-Game
./start.sh
```

To play 2 whole games without a display and check the result, run `./start.sh --check`.

`start.sh` compiles the sources and starts the game from the correct directory so the images can be loaded. It preserves your display configuration and does not stop other Java applications.

On Windows, or without Bash, run these commands from the repository root:

```text
javac Main.java
java -Dsun.java2d.xrender=false Main
```

Keep the `images/` directory beside the source files. If `javac` is missing, install a JDK rather than a runtime-only Java installation.

## Run the tests

The regression checks for card matching and restarts run without a display. From the repository root:

```bash
javac -d out *.java tests/*.java
java -Djava.awt.headless=true -cp out GameActionsTest
java -Djava.awt.headless=true -cp out FullGameTest
```

A successful run prints a line starting with `PASS:` and a last line starting with `OK:`. The same checks run in GitHub Actions on every push and pull request.

## Play

1. Click a face-down card to reveal it.
2. Click another face-down card to attempt a match.
3. Matched pairs stay revealed; unmatched cards turn back over.
4. Use **New Game** to reset the turn count and the pairs and start again.

## Source guide

| File | Responsibility |
| --- | --- |
| [Main.java](Main.java) | Window, controls, and card grid |
| [MemoryGame.java](MemoryGame.java) | Board state, turn count, and shuffling |
| [GameActions.java](GameActions.java) | Click handling, pair checks, and restart actions |
| [CustomIcon.java](CustomIcon.java) | Card images and per-card state |
| [tests/GameActionsTest.java](tests/GameActionsTest.java) | Headless regression checks for matching, mismatches and restarts |
| [tests/FullGameTest.java](tests/FullGameTest.java) | Plays 1 won game and 1 lost game without a display |
| [start.sh](start.sh) | 1-command start |

## Copyright

© Ata Turhan. All rights reserved. This repository has no open-source license: its code may not be copied, modified or redistributed.
