// LC 227 · Basic Calculator II · Medium
// Run: java BasicCalculatorII.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class BasicCalculatorII {
    // ===== SOLUTION =====
    static class Solution {
        public int calculate(String s) {
            Deque<Integer> stack = new ArrayDeque<>();

            char prevOperator = '+';
            int num = 0;

            for (int i=0 ; i<s.length() ; i++) {
                char c = s.charAt(i);

                if (Character.isDigit(c)) {
                    num = num * 10 + (c - '0');
                }

                if ((!Character.isDigit(c) && c != ' ') || i == s.length() -1) {
                    switch (prevOperator) {
                        case '+':
                            stack.push(num);
                            break;
                        case '-':
                            stack.push(-num);
                            break;
                        case '*':
                            int prev = stack.pop();
                            stack.push(prev * num);
                            break;
                        case '/':
                            int prev2 = stack.pop();
                            stack.push(prev2 / num);
                            break;
                        default:
                            break;
                    }

                    prevOperator = c;
                    num = 0;
                }
            }

            int res = 0;
            while (!stack.isEmpty()) {
                res += stack.pop();
            }

            return res;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("multiply first", s.calculate("3+2*2"),
                7);
        check("spaces and division", s.calculate(" 3/2 "),
                1);
        check("subtract a division", s.calculate("14-3/2"),
                13);
        check("left to right", s.calculate("100/10*2"),
                20);
        check("multi-digit number", s.calculate("42"),
                42);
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
