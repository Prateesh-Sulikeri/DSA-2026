// LC 19 · Remove Nth Node From End of List · Medium
// Run: java RemoveNthNodeFromEnd.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class RemoveNthNodeFromEnd {
    // ===== SOLUTION =====
    static class Solution {
        public ListNode removeNthFromEnd(ListNode head, int n) {
            ListNode dummy = new ListNode(0);
            dummy.next = head;

            ListNode slow = dummy;
            ListNode fast = dummy;

            for (int i=1 ; i<n+1 ; i++) {
                fast = fast.next;
            }

            while (fast.next != null) {
                fast = fast.next;
                slow = slow.next;
            }
            slow.next = slow.next.next;
            return dummy.next;
        }
    }

    // Given by LeetCode
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) {this.val = val; this.next = next;};
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", values(s.removeNthFromEnd(list(1, 2, 3, 4, 5), 2)),
                List.of(1, 2, 3, 5));
        check("only one node", values(s.removeNthFromEnd(list(1), 1)),
                List.of());
        check("remove the last node", values(s.removeNthFromEnd(list(1, 2), 1)),
                List.of(1));
        check("remove the head", values(s.removeNthFromEnd(list(1, 2, 3), 3)),
                List.of(2, 3));
        done();
    }

    static ListNode list(int... v) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int x : v) tail = tail.next = new ListNode(x);
        return dummy.next;
    }

    static List<Integer> values(ListNode head) {
        List<Integer> out = new ArrayList<>();
        for (; head != null && out.size() < 100; head = head.next) out.add(head.val); // cap stops an accidental cycle
        return out;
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
