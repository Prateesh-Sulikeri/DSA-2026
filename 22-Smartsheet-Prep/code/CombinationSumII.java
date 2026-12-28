// LC 40 · Combination Sum II · Medium
// Run: java CombinationSumII.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;


public class CombinationSumII {
    // ===== SOLUTION =====
    static class Solution {
        public List<List<Integer>> combinationSum2(int[] candidates, int target) {
            List<List<Integer>> res = new ArrayList<>();

            /*
                for the cross question where I would also need to return a set of unique number I can return a new class called Result with a List<List<Integer> combinations & a Set<Integer> uniqueElems
                Set<Integer> uniqueElems = new HashSet<>();
            */
            Arrays.sort(candidates);

            /*
                backtrack(candidates, target, 0, new ArrayList<>(), res, uniqueElems);
            */

            backtrack(candidates, target, 0, new ArrayList<>(), res);
            /*
                for the cross question I would create the result object and return that
                Result resObj = new Result(res, uniqueElems);
                retrurn resObj;
            */
            return res;
        }

        private void backtrack (
            int[] candidates,
            int remaining,
            int start,
            List<Integer> current,
            List<List<Integer>> res
            /*
                for the corss question would include the set here
                Set<Integer> uniqueElems
            */
        ) {

            if (remaining == 0) {
                res.add(new ArrayList<>(current));
                /*
                    for the cross question I would add all the unique elements from the current into the set here
                    uniqueElems.addAll(current);
                */
                return;
            }

            for (int i=start ; i<candidates.length ; i++) {
                if (i > start && candidates[i] == candidates[i-1]) continue;
                if (candidates[i] > remaining) break;

                current.add(candidates[i]);
                backtrack(candidates, remaining - candidates[i], i+1, current, res);
                current.remove(current.size() - 1);
            }
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", norm(s.combinationSum2(new int[]{10, 1, 2, 7, 6, 1, 5}, 8)),
                norm(List.of(List.of(1, 1, 6), List.of(1, 2, 5), List.of(1, 7), List.of(2, 6))));
        check("example 2", norm(s.combinationSum2(new int[]{2, 5, 2, 1, 2}, 5)),
                norm(List.of(List.of(1, 2, 2), List.of(5))));
        check("all the same", norm(s.combinationSum2(new int[]{1, 1, 1}, 2)),
                List.of(List.of(1, 1)));
        check("impossible target", norm(s.combinationSum2(new int[]{3}, 2)),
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
