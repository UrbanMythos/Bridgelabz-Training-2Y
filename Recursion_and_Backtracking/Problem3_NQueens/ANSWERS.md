# Problem 3 – N-Queens Optimisation

## a) 8x8 search spaces
* Brute force (choose any 8 of 64 squares): C(64,8) = **4,426,165,368** placements (N^N = 8^8 = 16,777,216 if you already place one queen per row).
* One queen per row and per column (permutations): 8! = **40,320**.
* Backtracking with column/diagonal pruning: measured **2,056 queen placements** to enumerate all 92 solutions, and only **113 placements** to reach the first solution. Reason: most branches die by rows 3-5 as columns and diagonals fill up.

## b) Optimised design
`board[row]=col` (O(N) memory instead of O(N²)), plus boolean arrays `col[]`, `d1[row-col+n-1]`, `d2[row+col]`. `isSafe` becomes **O(1)** instead of O(N) scanning. See `NQueens.solveFirst`.

## c) Trace N=4 (run the program for the full log)
```
place r0 c0 -> place r1 c2 -> row2 has no safe col -> BACKTRACK r1
place r1 c3 -> place r2 c1 -> row3 no safe col -> BACKTRACK r2, r1, r0
place r0 c1 -> r1 c3 -> r2 c0 -> r3 c2  => board = [1,3,0,2]   (first solution)
```
Each placement sets col[c], d1[r-c+3], d2[r+c]; each backtrack clears them.

## d) First solution fast
Return `true` immediately up the recursion (no result list); optionally try columns in heuristic order (e.g. centre first), use bitmasks, or for large N use the constructive O(N) closed-form placement / min-conflicts heuristic.

## e) Forbidden squares
Add `if (forbidden[row][col]) continue;`. Worst case remains O(N!) (still bounded by it); pruning gets *better* because fewer squares are candidates, though some rows may have no legal square so the solution count can drop to 0. Extra O(N²) memory for the forbidden grid, O(1) lookup.
