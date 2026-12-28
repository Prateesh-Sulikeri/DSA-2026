// LC 53 · Maximum Subarray · Medium
// Run: java MaximumSubarray.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class MaximumSubarray {
    // ===== SOLUTION =====
    static class Solution {
        public int maxSubArray(int[] nums) {
            int curSum = 0;
            int maxSum = Integer.MIN_VALUE;

            for (int n : nums) {
                curSum = Math.max(n, curSum + n);
                maxSum = Math.max(maxSum, curSum);
            }

            return maxSum;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}),
                6);
        check("single negative", s.maxSubArray(new int[]{-1}),
                -1);
        check("all negative", s.maxSubArray(new int[]{-3, -2}),
                -2);
        check("whole array", s.maxSubArray(new int[]{5, 4, -1, 7, 8}),
                23);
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
