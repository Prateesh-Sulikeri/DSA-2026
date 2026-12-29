// LC 206 · Reverse Linked List · Easy
// Run: java ReverseLinkedList.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class ReverseLinkedList {
    // ===== SOLUTION =====
    static class Solution {
        public ListNode reverseList(ListNode head) {
            ListNode prev = null;
            ListNode curr = head;

            while (curr != null) {
                ListNode saved = curr.next;
                curr.next = prev;
                prev = curr;
                curr = saved;
            }

            return prev;
        }
    }

    // Given by LeetCode
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("three nodes", values(s.reverseList(list(1, 2, 3))),
                List.of(3, 2, 1));
        check("one node", values(s.reverseList(list(1))),
                List.of(1));
        check("empty list", values(s.reverseList(null)),
                List.of());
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
