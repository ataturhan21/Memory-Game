# What is proven

Each claim this project makes, with its proof. The tests are in [`tests`](https://github.com/ataturhan21/Memory-Game/tree/main/tests), and [GitHub Actions](https://github.com/ataturhan21/Memory-Game/actions/workflows/java-tests.yml) runs them. "Start check" is `./start.sh --check`, whose output is on the [demo page](index.md).

| Claim | Proof | State |
| --- | --- | --- |
| A fresh clone compiles with 1 command and without extra libraries | Start check; the `start` job in GitHub Actions repeats it | proven |
| The board has 12 cards in 6 pairs, and finding all 6 ends the game | `FullGameTest`, game 1: 6 pairs in 6 turns, all cards stay open | proven |
| A game stops after 15 turns | `FullGameTest`, game 2: a click after turn 15 does nothing | proven |
| Matched cards stay open and unmatched cards turn back | `GameActionsTest`: match and mismatch checks | proven |
| **New Game** resets the turn count and the pairs, also in the middle of a turn | `GameActionsTest`: restart during a match and during a mismatch | proven |
| Extra clicks during a turn are ignored | `GameActionsTest`: 2 cards at most are active | proven |

## Not proven yet

| Claim | What is missing | State |
| --- | --- | --- |
| The window looks right on every system | Only 1 screenshot exists; the tests run without a display | not proven |
| The messages for a win, a loss and a new game open | They need a display, so the tests skip them | not proven |
| **New Game** changes the order of the cards | A test that compares the order before and after | not proven |
| It starts on Windows with the 2 commands in the README | A recorded run on Windows | not proven |
