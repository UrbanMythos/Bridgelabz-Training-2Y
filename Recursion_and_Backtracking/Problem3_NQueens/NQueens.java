import java.util.*;

/** Problem 3: Optimised N-Queens (1D array + diagonal arrays), first-solution, count, forbidden squares. */
public class NQueens {
    int n; int[] board;                       // board[row] = column of queen
    boolean[] col, d1, d2;                    // column, (row-col+n-1) diagonal, (row+col) diagonal
    boolean[][] forbidden;                    // optional
    boolean trace; long nodes = 0;

    NQueens(int n, boolean[][] forbidden, boolean trace) {
        this.n = n; this.forbidden = forbidden; this.trace = trace;
        board = new int[n]; Arrays.fill(board, -1);
        col = new boolean[n]; d1 = new boolean[2 * n - 1]; d2 = new boolean[2 * n - 1];
    }

    // d) stops at the first solution (returns true up the stack)
    boolean solveFirst(int row) {
        if (row == n) return true;
        for (int c = 0; c < n; c++) {
            nodes++;
            if (forbidden != null && forbidden[row][c]) continue;          // e) forbidden square
            if (col[c] || d1[row - c + n - 1] || d2[row + c]) continue;    // O(1) safety check
            board[row] = c; col[c] = d1[row - c + n - 1] = d2[row + c] = true;
            if (trace) System.out.println("place  row " + row + " col " + c + "  board=" + Arrays.toString(board)
                + " col=" + Arrays.toString(col) + " d1=" + Arrays.toString(d1) + " d2=" + Arrays.toString(d2));
            if (solveFirst(row + 1)) return true;
            col[c] = d1[row - c + n - 1] = d2[row + c] = false; board[row] = -1;
            if (trace) System.out.println("BACKTRACK remove row " + row + " col " + c + "  board=" + Arrays.toString(board));
        }
        return false;
    }

    long countAll(int row) {
        if (row == n) return 1;
        long cnt = 0;
        for (int c = 0; c < n; c++) {
            if (forbidden != null && forbidden[row][c]) continue;
            if (col[c] || d1[row - c + n - 1] || d2[row + c]) continue;
            col[c] = d1[row - c + n - 1] = d2[row + c] = true;
            cnt += countAll(row + 1);
            col[c] = d1[row - c + n - 1] = d2[row + c] = false;
        }
        return cnt;
    }

    void print() {
        for (int r = 0; r < n; r++) {
            StringBuilder sb = new StringBuilder();
            for (int c = 0; c < n; c++) sb.append(board[r] == c ? "Q " : (forbidden != null && forbidden[r][c] ? "X " : ". "));
            System.out.println(sb);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 4-Queens trace ===");
        NQueens q = new NQueens(4, null, true);
        if (q.solveFirst(0)) { System.out.println("\nSolution: " + Arrays.toString(q.board)); q.print(); }

        System.out.println("\nSolution counts:");
        for (int n : new int[]{1, 4, 8, 10}) System.out.println("  N=" + n + " -> " + new NQueens(n, null, false).countAll(0));

        NQueens big = new NQueens(8, null, false);
        big.solveFirst(0);
        System.out.println("\n8-Queens first solution (column attempts: " + big.nodes + "): " + Arrays.toString(big.board));

        boolean[][] f = new boolean[4][4]; f[0][1] = true;   // forbid the usual first-row spot
        NQueens fq = new NQueens(4, f, false);
        System.out.println("\n4-Queens with (0,1) forbidden, first solution:");
        if (fq.solveFirst(0)) fq.print();
    }
}
