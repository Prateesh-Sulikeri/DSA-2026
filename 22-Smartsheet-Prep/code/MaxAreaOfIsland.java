// LC 695 · Max Area of Island · Medium
// Run: java MaxAreaOfIsland.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class MaxAreaOfIsland {
    // ===== SOLUTION =====
    static class Solution {
        public int maxAreaOfIsland(int[][] grid) {
            return -1; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("no land", s.maxAreaOfIsland(new int[][]{{0, 0}, {0, 0}}),
                0);
        check("one island", s.maxAreaOfIsland(new int[][]{{1, 1}, {0, 1}}),
                3);
        check("diagonals do not count", s.maxAreaOfIsland(new int[][]{{1, 0}, {0, 1}}),
                1);
        check("two islands", s.maxAreaOfIsland(new int[][]{{1, 0, 1, 1}, {1, 0, 1, 1}}),
                4);
        done();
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
