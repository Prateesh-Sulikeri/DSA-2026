// LC 49 · Group Anagrams · Medium
// Run: java GroupAnagrams.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class GroupAnagrams {
    // ===== SOLUTION =====
    static class Solution {
        public List<List<String>> groupAnagrams(String[] strs) {
            /*
                {"eat", "tea", "tan", "ate", "nat", "bat"}
                {{eat, tea, ate}, {bat}, {"nat, tan"}}

                s -> charArray -> sort -> If Key is present in the map append the s to the value list : else add the key & then the value

                Map<String, List<String>> hash O(n)

                for (s-> strs) : O(n)
                    keyCh = s.toCharArray() O(t)
                    Arrays.sort(keyCh) O(t log t)

                    hash.computeIfAbsent(keyCh, k -> new ArrayList<>()).add(s)

                return hash.values();

                SC: O(n)
                TC: O(n * t log t)


                // Approach 2:
                for (s-> strs) : O(n)
                    int[] keyCh = new int[26];
                    for (c -> s):
                        int[c - 'a']++

                    List<Integer> key = Arrays.stream(key).asList.bound();

                    hash.computeIfAbsent(key, k -> new ArrayList<>()).add(s)

                return hash.values();
            */

            Map<List<Integer>, List<String>> anagramMap = new HashMap<>();

            for (String s : strs) {
                int[] keyFreq = new int[26];

                for (Character c : s.toCharArray()) {
                    keyFreq[c - 'a']++;
                }

                List<Integer> key = Arrays.stream(keyFreq).boxed().toList();
                anagramMap.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
            }

            return new ArrayList<>(anagramMap.values());
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", norm(s.groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"})),
                norm(List.of(List.of("bat"), List.of("nat", "tan"), List.of("ate", "eat", "tea"))));
        check("empty string", norm(s.groupAnagrams(new String[]{""})),
                norm(List.of(List.of(""))));
        check("duplicate words", norm(s.groupAnagrams(new String[]{"ab", "ba", "ab"})),
                norm(List.of(List.of("ab", "ab", "ba"))));
        check("same letters, different counts", norm(s.groupAnagrams(new String[]{"aab", "abb"})),
                norm(List.of(List.of("aab"), List.of("abb"))));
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
