// LC 739 · Daily Temperatures · Medium
// Run: java DailyTemperatures.java   (from "03-Stack/code/")

import java.util.*;

public class DailyTemperatures {
    // ===== SOLUTION =====
    static class Solution {
        public int[] dailyTemperatures(int[] temperatures) {
            int[] res = new int[temperatures.length];
            record Pair(int first, int second) {}
            Deque<Pair> stack = new ArrayDeque<>();

            for (int i=0 ; i<temperatures.length ; i++) {
                while (!stack.isEmpty() && temperatures[i] > stack.peek().first()) {
                    Pair top = stack.pop();
                    res[top.second()] = i - top.second();
                }
                stack.push(new Pair(temperatures[i], i));
            }

            return res;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.dailyTemperatures(new int[]{73, 74, 75, 71, 69, 72, 76, 73}),
                new int[]{1, 1, 4, 2, 1, 1, 0, 0});
        check("always warmer", s.dailyTemperatures(new int[]{30, 40, 50, 60}),
                new int[]{1, 1, 1, 0});
        check("always colder", s.dailyTemperatures(new int[]{60, 50, 40}),
                new int[]{0, 0, 0});
        check("equal is not warmer", s.dailyTemperatures(new int[]{70, 70, 71}),
                new int[]{2, 1, 0});
        check("one day", s.dailyTemperatures(new int[]{50}),
                new int[]{0});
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
