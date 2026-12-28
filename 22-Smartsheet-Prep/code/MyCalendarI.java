// LC 729 · My Calendar I · Medium
// Run: java MyCalendarI.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class MyCalendarI {
    // ===== SOLUTION =====
    static class MyCalendar {
        public MyCalendar() {
            // TODO
        }

        public boolean book(int startTime, int endTime) {
            return false; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        MyCalendar c = new MyCalendar();
        check("first booking", c.book(10, 20), true);
        check("overlaps the end", c.book(15, 25), false);
        check("starts when another ends", c.book(20, 30), true);
        check("covers existing bookings", c.book(5, 40), false);
        check("inside a booking", c.book(12, 13), false);
        check("ends when another starts", c.book(5, 10), true);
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
