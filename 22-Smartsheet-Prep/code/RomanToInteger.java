// LC 13 · Roman to Integer · Easy
// Run: java RomanToInteger.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;


public class RomanToInteger {
    // ===== SOLUTION =====
    static class Solution {
        public int romanToInt(String s) {
            Map<Character, Integer> roman = Map.of(
                'I', 1,
                'V', 5,
                'X', 10,
                'L', 50,
                'C', 100,
                'D', 500,
                'M', 1000
            );

            int res = 0;

            for (int i=0 ; i<s.length() ; i++) {
                if (i+1 < s.length() && roman.get(s.charAt(i)) < roman.get(s.charAt(i+1)))
                    res -= roman.get(s.charAt(i));
                else
                    res += roman.get(s.charAt(i));
            }
            return res;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("only additions", s.romanToInt("III"),
                3);
        check("one subtraction", s.romanToInt("IV"),
                4);
        check("mixed", s.romanToInt("LVIII"),
                58);
        check("many subtractions", s.romanToInt("MCMXCIV"),
                1994);
        check("single symbol", s.romanToInt("M"),
                1000);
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
