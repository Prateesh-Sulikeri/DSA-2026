// LC 56 · Merge Intervals · Medium
// Run: java MergeIntervals.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class MergeIntervals {
    // ===== SOLUTION =====
    static class Solution {
        public int[][] merge(int[][] intervals) {
            Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

            List<int[]> merged = new ArrayList<>();

            for (int[] interval : intervals) {
                if (merged.isEmpty() || merged.get(merged.size() - 1)[1] < interval[0]) {
                    merged.add(interval);
                }
                else {
                    int[] last = merged.get(merged.size() - 1);
                    last[1] = Math.max(last[1], interval[1]);
                }
            }

            return merged.toArray(new int[merged.size()][]);
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.merge(new int[][]{{1, 3}, {2, 6}, {8, 10}, {15, 18}}),
                new int[][]{{1, 6}, {8, 10}, {15, 18}});
        check("touching", s.merge(new int[][]{{1, 4}, {4, 5}}),
                new int[][]{{1, 5}});
        check("one inside another", s.merge(new int[][]{{1, 10}, {2, 3}}),
                new int[][]{{1, 10}});
        check("unsorted input", s.merge(new int[][]{{5, 6}, {1, 2}}),
                new int[][]{{1, 2}, {5, 6}});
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
