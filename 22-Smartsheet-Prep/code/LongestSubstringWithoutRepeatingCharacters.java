// LC 3 · Longest Substring Without Repeating Characters · Medium
// Run: java LongestSubstringWithoutRepeatingCharacters.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class LongestSubstringWithoutRepeatingCharacters {
    // ===== SOLUTION =====
    static class Solution {
        public int lengthOfLongestSubstring(String s) {
            Set<Character> seen = new HashSet<>();

            int maxLen = 0;
            int left = 0;

            for (int right=0 ; right<s.length() ; right++) {
                if (!seen.contains(s.charAt(right))) {
                    seen.add(s.charAt(right));
                    int winSize = right - left + 1;
                    maxLen = Math.max(maxLen, winSize);
                }
                else {
                    while (s.charAt(left) != s.charAt(right)) {
                        seen.remove(s.charAt(left));
                        left++;
                    }
                    seen.remove(s.charAt(left));
                    left++;
                    seen.add(s.charAt(right));
                }
            }

            return maxLen;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.lengthOfLongestSubstring("abcabcbb"),
                3);
        check("all the same", s.lengthOfLongestSubstring("bbbbb"),
                1);
        check("empty string", s.lengthOfLongestSubstring(""),
                0);
        check("old repeat outside the window", s.lengthOfLongestSubstring("abba"),
                2);
        check("all unique", s.lengthOfLongestSubstring("abcd"),
                4);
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
