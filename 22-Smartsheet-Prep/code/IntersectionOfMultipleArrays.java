// LC 2248 · Intersection of Multiple Arrays · Easy
// Run: java IntersectionOfMultipleArrays.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class IntersectionOfMultipleArrays {
    // ===== SOLUTION =====
    static class Solution {
        public List<Integer> intersection(int[][] nums) {
            return null; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.intersection(new int[][]{{3, 1, 2, 4, 5}, {1, 2, 3, 4}, {3, 4, 5, 6}}),
                List.of(3, 4));
        check("nothing in common", s.intersection(new int[][]{{1, 2, 3}, {4, 5, 6}}),
                List.of());
        check("one array, answer must be sorted", s.intersection(new int[][]{{3, 1, 2}}),
                List.of(1, 2, 3));
        check("in the first and last, not the middle", s.intersection(new int[][]{{7, 1}, {1, 2}, {7, 1}}),
                List.of(1));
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
