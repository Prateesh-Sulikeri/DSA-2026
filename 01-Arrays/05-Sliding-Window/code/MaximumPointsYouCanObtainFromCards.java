// LC 1423 · Maximum Points You Can Obtain from Cards · Medium
// Run: java MaximumPointsYouCanObtainFromCards.java   (from "01-Arrays/05-Sliding-Window/code/")

import java.util.Arrays;
import java.util.stream.IntStream;

public class MaximumPointsYouCanObtainFromCards {
    // ===== SOLUTION =====
    static class Solution {
        // Approach 1: take k from the left, then swap left cards for right cards one at a time
        public int maxScore(int[] cardPoints, int k) {
            int n = cardPoints.length;
            int windowSize = n - k;

            int totalSum = Arrays.stream(cardPoints).sum(); // TC: O(n)

            int windowSum = IntStream.range(0, windowSize)
                .map(i -> cardPoints[i])
                .sum(); // TC: O(n - k)

            int minSum = windowSum;

            for (int i = windowSize; i < n; i++) {
                windowSum += cardPoints[i] - cardPoints[i - windowSize];
                minSum = Math.min(minSum, windowSum);
            } // TC: O(k)

            return totalSum - minSum;
        }
        // TC: O(n)
        // SC: O(1)

        // Approach 2: total − the smallest middle window of size n − k
        public int maxScore2(int[] cardPoints, int k) {
            return -1; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();
        check("example 1", s.maxScore(new int[]{1, 2, 3, 4, 5, 6, 1}, 3), 12);
        check("example 2", s.maxScore(new int[]{2, 2, 2}, 2), 4);
        check("example 3 (k equals n)", s.maxScore(new int[]{9, 7, 7, 9, 7, 7, 9}, 7), 55);
        check("k = 1", s.maxScore(new int[]{1, 1000, 1}, 1), 1);
        check("mix of both ends", s.maxScore(new int[]{100, 40, 17, 9, 73, 75}, 3), 248);
        check("all from the right", s.maxScore(new int[]{1, 1, 1, 9, 9}, 2), 18);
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
