// LC 704 · Binary Search · Easy
// Run: java BinarySearch.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class BinarySearch {
    // ===== SOLUTION =====
    static class Solution {
        public int search(int[] nums, int target) {
            int left = 0;
            int right = nums.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (nums[mid] == target) return mid;

                if (nums[mid] < target)
                    left = mid + 1;
                else
                    right = mid - 1;
            }

            return -1;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("found", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 9),
                4);
        check("missing", s.search(new int[]{-1, 0, 3, 5, 9, 12}, 2),
                -1);
        check("one element", s.search(new int[]{5}, 5),
                0);
        check("first element", s.search(new int[]{1, 2, 3}, 1),
                0);
        check("last element", s.search(new int[]{1, 2, 3}, 3),
                2);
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
