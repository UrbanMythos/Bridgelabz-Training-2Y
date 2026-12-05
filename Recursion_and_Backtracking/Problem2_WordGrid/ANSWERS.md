# Problem 2 – Word Puzzle (Backtracking)

## a) Framework
| Element | Definition |
|---|---|
| State | current cell (r,c), index `idx` of letter to match, `visited[][]`, current path |
| Choices | the 8 neighbours (H, V, diagonal) |
| Constraints | inside grid, not visited, `grid[r][c] == word[idx]` |
| Goal | `idx == len(word)-1` matched (all letters used) |

Pseudocode is implemented in `WordGrid.java` (`find`).

## b) Decision tree for "DREAM"
Only one 'D' exists -> (2,0); its only neighbouring 'R' is (1,1).
```
D(2,0)
 +- R(1,1)
     +- E(1,2)
     |    +- A(1,3) - M(2,3)   [OK] DREAM
     |    +- A(2,2) - M(2,3)   [OK] DREAM
     +- E(2,1)
          +- A(2,2) - M(2,3)   [OK] DREAM
```
Other neighbours of D (O, E(3,0), L, ...) fail the letter test at step 2 and are pruned at once. Other neighbours of R (C, A, T, O, E...) that are not 'E' are pruned too. Backtracking points appear in the program trace when a branch (e.g. starting at a 'D'-less cell, or A(0,1)) fails.

## c) Trace
Choose D(2,0) → R(1,1) → E(1,2) → A(1,3) → M(2,3) = goal (first path found). Failed starts (e.g. A(0,1)) are undone before that. Each undo resets `visited` and pops the path, so state is restored exactly. (Run the program to see backtrack messages.)

## d) Complexity
N·M start cells, then up to 8 choices per step for L-1 steps: **worst case O(N·M·8^L)** (practically closer to 7^L because you cannot step back onto the previous cell). Pruning on letter mismatch makes real runs far faster. Space O(L) recursion + O(N·M) visited.

## e) All ways
Do not return `true` on success; copy the path into a `List<List<String>>` results list, then undo and continue (see `findAll`). Extra data structure: **result list of paths** (and the path stack). Program output shows 3 ways for DREAM.
