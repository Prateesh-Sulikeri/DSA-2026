// LC 2461 · Maximum Sum of Distinct Subarrays With Length K · Medium
// Run: java MaximumSumOfDistinctSubarraysWithLengthK.java   (from "01-Arrays/05-Sliding-Window/code/")

import java.util.*;

public class MaximumSumOfDistinctSubarraysWithLengthK {
    // ===== SOLUTION =====
    static class Solution {
        public long maximumSubarraySum(int[] nums, int k) {
            long maxSum = 0;
            long windowSum = 0;

            int n = nums.length;
            int i = 0;
            int j = 0;

            Set<Integer> seen = new HashSet<>(); // SC: O(k), the window never holds more than k values

            while (j < n) {
                while (seen.contains(nums[j])) {
                    seen.remove(nums[i]);
                    windowSum -= nums[i];
                    i++;
                } // TC: O(n) in total over the whole run, since i only moves forward and stops at n

                seen.add(nums[j]);
                windowSum += nums[j];
                j++;

                if (j - i == k) {
                    maxSum = Math.max(maxSum, windowSum);

                    seen.remove(nums[i]);
                    windowSum -= nums[i];
                    i++;
                }
            } // TC: O(n), j moves n times

            return maxSum;
        }
        // TC: O(n), each index enters the window once (j) and leaves at most once (i): 2n steps
        // SC: O(k)
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();
        check("example 1", s.maximumSubarraySum(new int[]{1, 5, 4, 2, 9, 9, 9}, 3), 15L);
        check("example 2 (no valid window)", s.maximumSubarraySum(new int[]{4, 4, 4}, 3), 0L);
        check("k = 1", s.maximumSubarraySum(new int[]{3, 7, 2}, 1), 7L);
        check("k equals n, all distinct", s.maximumSubarraySum(new int[]{1, 2, 3, 4}, 4), 10L);
        check("k equals n, one repeat", s.maximumSubarraySum(new int[]{1, 2, 1, 4}, 4), 0L);
        check("duplicate leaves the window", s.maximumSubarraySum(new int[]{1, 1, 2, 3}, 2), 5L);
        check("same value far apart is fine", s.maximumSubarraySum(new int[]{9, 1, 2, 9}, 3), 12L);
        int[] big = new int[100_000];
        for (int i = 0; i < big.length; i++) big[i] = i + 1;
        check("sum overflows int", s.maximumSubarraySum(big, big.length), 5_000_050_000L);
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
