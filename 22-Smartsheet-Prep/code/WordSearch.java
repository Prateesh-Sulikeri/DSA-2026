// LC 79 · Word Search · Medium
// Run: java WordSearch.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class WordSearch {
    // ===== SOLUTION =====
    static class Solution {
        public boolean exist(char[][] board, String word) {
            return false; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.exist(board(), "ABCCED"),
                true);
        check("example 2", s.exist(board(), "SEE"),
                true);
        check("cannot use a cell twice", s.exist(board(), "ABCB"),
                false);
        check("must undo after a dead end", s.exist(new char[][]{{'C', 'A', 'A'}, {'A', 'A', 'A'}, {'B', 'C', 'D'}}, "AAB"),
                true);
        check("one cell", s.exist(new char[][]{{'A'}}, "A"),
                true);
        done();
    }

    static final char[][] BOARD = {
        {'A', 'B', 'C', 'E'},
        {'S', 'F', 'C', 'S'},
        {'A', 'D', 'E', 'E'}
    };

    // A fresh copy each time, in case the solution marks cells in the board
    static char[][] board() {
        char[][] copy = new char[BOARD.length][];
        for (int i = 0; i < BOARD.length; i++) copy[i] = BOARD[i].clone();
        return copy;
    }

    // ---- test helpers ----
    static int passed = 0, total = 0;

    static void check(String name, Object actual, Object expected) {
        total++;
        boolean ok = Objects.deepEquals(actual, expected);
        if (ok) passed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "  got " + show(actual) + ", expected " + show(expected)));
    }

    static String show(Object o) {
        String text = Arrays.deepToString(new Object[]{o});
        return text.substring(1, text.length() - 1);
    }

    static void done() {
        System.out.println(passed + "/" + total + " passed");
        if (passed != total) System.exit(1);
    }
}
