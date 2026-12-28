// LC 146 · LRU Cache · Medium
// Run: java LruCache.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class LruCache {
    // ===== SOLUTION =====
    static class LRUCache {
        public LRUCache(int capacity) {
            // TODO
        }

        public int get(int key) {
            return -2; // TODO
        }

        public void put(int key, int value) {
            // TODO
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        LRUCache c = new LRUCache(2);
        c.put(1, 1);
        c.put(2, 2);
        check("get a stored key", c.get(1), 1);
        c.put(3, 3);
        check("least recently used is evicted", c.get(2), -1);
        check("recently read key survives", c.get(1), 1);
        c.put(1, 10);
        check("update an existing key", c.get(1), 10);
        c.put(4, 4);
        check("evicts 3, not the updated key", c.get(3), -1);
        check("updated key survives", c.get(1), 10);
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
