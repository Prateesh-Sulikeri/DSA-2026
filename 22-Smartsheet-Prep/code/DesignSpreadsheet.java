// LC 3484 · Design Spreadsheet · Medium
// Run: java DesignSpreadsheet.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class DesignSpreadsheet {
    // ===== SOLUTION =====
    static class Spreadsheet {
        public Spreadsheet(int rows) {
            // TODO
        }

        public void setCell(String cell, int value) {
            // TODO
        }

        public void resetCell(String cell) {
            // TODO
        }

        public int getValue(String formula) {
            return -1; // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Spreadsheet s = new Spreadsheet(3);
        check("two numbers", s.getValue("=5+7"), 12);
        s.setCell("A1", 10);
        check("cell + number", s.getValue("=A1+6"), 16);
        s.setCell("B2", 15);
        check("cell + cell", s.getValue("=A1+B2"), 25);
        s.resetCell("A1");
        check("reset cell counts as 0", s.getValue("=A1+B2"), 15);
        check("unset cell counts as 0", s.getValue("=C3+1"), 1);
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
