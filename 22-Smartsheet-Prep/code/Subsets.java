// LC 78 · Subsets · Medium
// Run: java Subsets.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class Subsets {
    // ===== SOLUTION =====
    static class Solution {
        public List<List<Integer>> subsets(int[] nums) {
            List<List<Integer>> res = new ArrayList<>();
            List<Integer> subset = new ArrayList<>();

            dfs(0, nums, subset, res);
            return res;
        }

        private void dfs(
            int index,
            int[] nums,
            List<Integer> subset,
            List<List<Integer>> res
        ) {
            if (index == nums.length) {
                res.add(new ArrayList<>(subset));
                return;
            }

            // Decision 1: Include current
            subset.add(nums[index]);
            dfs(index + 1, nums, subset, res);

            // Decision 2: Exclude current
            subset.remove(subset.size() - 1);
            dfs(index + 1, nums, subset, res);
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("three numbers", norm(s.subsets(new int[]{1, 2, 3})),
                norm(List.of(List.of(), List.of(1), List.of(2), List.of(3), List.of(1, 2), List.of(1, 3), List.of(2, 3), List.of(1, 2, 3))));
        check("single number", norm(s.subsets(new int[]{0})),
                norm(List.of(List.of(), List.of(0))));
        check("empty input", norm(s.subsets(new int[]{})),
                List.of(List.of()));
        done();
    }

    // Results can come back in any order, so sort inside each list, then sort the lists
    static <T extends Comparable<T>> List<List<T>> norm(List<List<T>> lists) {
        if (lists == null) return null;
        List<List<T>> out = new ArrayList<>();
        for (List<T> list : lists) {
            List<T> copy = new ArrayList<>(list);
            Collections.sort(copy);
            out.add(copy);
        }
        out.sort(Comparator.comparing(Object::toString));
        return out;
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
