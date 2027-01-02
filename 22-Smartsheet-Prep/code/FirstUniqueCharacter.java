// LC 387 · First Unique Character in a String · Easy
// Run: java FirstUniqueCharacter.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class FirstUniqueCharacter {
    // ===== SOLUTION =====
    static class Solution {
        public int firstUniqChar(String s) {
            int[] freq = new int[26];

            for (Character c : s.toCharArray()) {
                freq[c - 'a']++;
            }

            for (int i=0 ; i<s.length() ; i++) {
                if (freq[s.charAt(i) - 'a'] == 1)
                    return i;
            }

            return -1;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("first letter", s.firstUniqChar("leetcode"),
                0);
        check("later letter", s.firstUniqChar("loveleetcode"),
                2);
        check("no unique letter", s.firstUniqChar("aabb"),
                -1);
        check("string order, not a to z", s.firstUniqChar("zab"),
                0);
        check("empty string", s.firstUniqChar(""),
                -1);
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
