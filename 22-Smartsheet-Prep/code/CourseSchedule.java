// LC 207 · Course Schedule · Medium
// Run: java CourseSchedule.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class CourseSchedule {
    // ===== SOLUTION =====
    static class Solution {
        public boolean canFinish(int numCourses, int[][] prerequisites) {
            return false; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("one dependency", s.canFinish(2, new int[][]{{1, 0}}),
                true);
        check("two-course cycle", s.canFinish(2, new int[][]{{1, 0}, {0, 1}}),
                false);
        check("no prerequisites", s.canFinish(3, new int[][]{}),
                true);
        check("cycle away from the start", s.canFinish(4, new int[][]{{1, 0}, {2, 1}, {3, 2}, {1, 3}}),
                false);
        check("diamond, no cycle", s.canFinish(4, new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}}),
                true);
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
