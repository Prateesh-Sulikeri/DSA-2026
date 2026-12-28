// LC 8 · String to Integer (atoi) · Medium
// Run: java StringToIntegerAtoi.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class StringToIntegerAtoi {
    // ===== SOLUTION =====
    static class Solution {
        public int myAtoi(String s) {
            return -1; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("simple", s.myAtoi("42"),
                42);
        check("spaces and sign", s.myAtoi("   -42"),
                -42);
        check("stops at letters", s.myAtoi("4193 with words"),
                4193);
        check("starts with letters", s.myAtoi("words"),
                0);
        check("empty string", s.myAtoi(""),
                0);
        check("two signs", s.myAtoi("+-12"),
                0);
        check("too small", s.myAtoi("-91283472332"),
                Integer.MIN_VALUE);
        check("too big", s.myAtoi("91283472332"),
                Integer.MAX_VALUE);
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
