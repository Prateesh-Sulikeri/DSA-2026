// LC 39 · Combination Sum · Medium
// Run: java CombinationSum.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class CombinationSum {
    // ===== SOLUTION =====
    static class Solution {
        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>> res = new ArrayList<>();

            backtrack(candidates, target, 0, new ArrayList<>(), res);
            return res;
        }

        private void backtrack(
            int[] candidates,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> res
        ) {
            if (remaining < 0) return ;

            if (remaining == 0) {
                res.add(new ArrayList<>(current));
                return;
            }

            for (int i=start ; i<candidates.length ; i++) {
                if (candidates[i] > remaining) continue;

                current.add(candidates[i]);
                backtrack(candidates, remaining - candidates[i], i, current, res);
                current.remove(current.size() - 1);
            }
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", norm(s.combinationSum(new int[]{2, 3, 6, 7}, 7)),
                norm(List.of(List.of(2, 2, 3), List.of(7))));
        check("several ways", norm(s.combinationSum(new int[]{2, 3, 5}, 8)),
                norm(List.of(List.of(2, 2, 2, 2), List.of(2, 3, 3), List.of(3, 5))));
        check("impossible target", norm(s.combinationSum(new int[]{2}, 1)),
                List.of());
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
