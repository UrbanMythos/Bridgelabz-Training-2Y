import java.util.*;

/** Problem 2: Word search in a 4x4 grid (8 directions, no letter reuse) using backtracking. */
public class WordGrid {
    static final int[] DR = {-1,-1,-1, 0,0, 1,1,1};
    static final int[] DC = {-1, 0, 1,-1,1,-1,0,1};
    static boolean trace = true;

    // STATE: (row, col, index in word, visited[][], current path)
    // CHOICES: 8 neighbours   CONSTRAINTS: in bounds, not visited, letter == word[idx]
    // GOAL: idx == word.length()
    static boolean find(char[][] g, String w, int r, int c, int idx, boolean[][] vis, Deque<String> path) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || vis[r][c] || g[r][c] != w.charAt(idx)) return false;
        vis[r][c] = true;                                   // make choice
        path.addLast(g[r][c] + "(" + r + "," + c + ")");
        if (idx == w.length() - 1) return true;             // goal (keep state so path can be printed)
        for (int d = 0; d < 8; d++)
            if (find(g, w, r + DR[d], c + DC[d], idx + 1, vis, path)) return true;
        if (trace) System.out.println("  backtrack from " + path.peekLast());
        path.removeLast();                                  // undo choice
        vis[r][c] = false;
        return false;
    }

    static boolean exists(char[][] g, String w, Deque<String> path) {
        boolean[][] vis = new boolean[g.length][g[0].length];
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < g[0].length; j++)
                if (find(g, w, i, j, 0, vis, path)) return true;
        return false;
    }

    // e) ALL ways: don't stop at the first hit; copy path into a result list.
    static void findAll(char[][] g, String w, int r, int c, int idx, boolean[][] vis,
                        Deque<String> path, List<List<String>> out) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || vis[r][c] || g[r][c] != w.charAt(idx)) return;
        vis[r][c] = true; path.addLast(g[r][c] + "(" + r + "," + c + ")");
        if (idx == w.length() - 1) out.add(new ArrayList<>(path));
        else for (int d = 0; d < 8; d++) findAll(g, w, r + DR[d], c + DC[d], idx + 1, vis, path, out);
        path.removeLast(); vis[r][c] = false;
    }

    public static void main(String[] a) {
        char[][] g = { "CATS".toCharArray(), "OREA".toCharArray(), "DEAM".toCharArray(), "ELLS".toCharArray() };
        String word = "DREAM";
        Deque<String> path = new ArrayDeque<>();
        System.out.println("Searching '" + word + "' (backtracking trace):");
        boolean ok = exists(g, word, path);
        System.out.println("Found? " + ok + "  path: " + path);

        trace = false;
        List<List<String>> all = new ArrayList<>();
        boolean[][] vis = new boolean[4][4];
        for (int i = 0; i < 4; i++) for (int j = 0; j < 4; j++)
            findAll(g, word, i, j, 0, vis, new ArrayDeque<>(), all);
        System.out.println("\nAll ways to form '" + word + "': " + all.size());
        for (List<String> p : all) System.out.println("  " + p);
    }
}
