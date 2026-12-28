// LC 643 · Maximum Average Subarray I · Easy
// Run: java MaximumAverageSubarrayI.java   (from "01-Arrays/05-Sliding-Window/code/")

public class MaximumAverageSubarrayI {
    // ===== SOLUTION =====
    static class Solution {
        public double findMaxAverage(int[] nums, int k) {
            int n = nums.length;

            if (n == 1) return (double) nums[0];

            int windowSum = 0; // SC: O(1)
            for (int i=0 ; i<k ; i++) {
                windowSum += nums[i];
            } // TC: O(k)

            int maxSum = windowSum;

            for (int i=k ; i<n ; i++) {
                windowSum += nums[i] - nums[i-k];
                if (windowSum > maxSum) {
                    maxSum = windowSum;
                }
            } // TC: O(n - k)

            return (double) maxSum / k;

        }
        // TC: O(n)
        // SC: O(1)
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();
        check("example 1", s.findMaxAverage(new int[]{1, 12, -5, -6, 50, 3}, 4), 12.75);
        check("example 2", s.findMaxAverage(new int[]{5}, 1), 5.0);
        check("all negative", s.findMaxAverage(new int[]{-1, -2, -3}, 2), -1.5);
        check("k equals n", s.findMaxAverage(new int[]{1, 2, 3, 4}, 4), 2.5);
        check("best window at the end", s.findMaxAverage(new int[]{0, 1, 1, 3, 3}, 2), 3.0);
        check("k = 1", s.findMaxAverage(new int[]{3, -7, 9, 2}, 1), 9.0);
        done();
    }

    // ---- test helpers ----
    static int passed = 0, total = 0;

    static void check(String name, Object actual, Object expected) {
        total++;
        boolean ok = java.util.Objects.deepEquals(actual, expected);
        if (ok) passed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name + (ok ? "" : "  got " + actual + ", expected " + expected));
    }

    static void done() {
        System.out.println(passed + "/" + total + " passed");
        if (passed != total) System.exit(1);
    }
}
