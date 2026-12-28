// LC 20 · Valid Parentheses · Easy
// Run: java ValidParentheses.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class ValidParentheses {
    // ===== SOLUTION =====
    static class Solution {
        public boolean isValid(String s) {
            Deque<Character> stack = new ArrayDeque<>();

            for (char c: s.toCharArray()) {
                if (c == '(' || c == '{' || c == '[') {
                    stack.push(c);
                } else {
                    if (stack.isEmpty()) return false;

                    char top = stack.peek();

                    if (
                        (c == ')' && top != '(') ||
                            (c == '}' && top != '{') ||
                        (c == ']' && top != '[')
                    ) {
                        return false;
                    }

                    stack.pop();
                }
            }

            return stack.isEmpty();
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("three pairs", s.isValid("()[]{}"),
                true);
        check("nested", s.isValid("{[]}"),
                true);
        check("wrong order", s.isValid("([)]"),
                false);
        check("only a closing bracket", s.isValid("]"),
                false);
        check("never closed", s.isValid("("),
                false);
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
