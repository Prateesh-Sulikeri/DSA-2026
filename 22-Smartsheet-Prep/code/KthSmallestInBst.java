// LC 230 · Kth Smallest Element in a BST · Medium
// Run: java KthSmallestInBst.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class KthSmallestInBst {
    // ===== SOLUTION =====
    static class Solution {
        int result = -1;
        int count = 0;
        public int kthSmallest(TreeNode root, int k) {
            result = -1;
            count = 0;
            inorder(root, k);
            return result;
        }

        private void inorder(TreeNode node, int k) {
            if (node == null || count >= k) return;

            inorder(node.left, k);
            count++;

            if (count == k) {
                result = node.val;
                return;
            }

            inorder(node.right, k);
        }
    }

    // Given by LeetCode
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.kthSmallest(tree(3, 1, 4, null, 2), 1),
                1);
        check("example 2", s.kthSmallest(tree(5, 3, 6, 2, 4, null, null, 1), 3),
                3);
        check("one node", s.kthSmallest(tree(1), 1),
                1);
        check("k is the largest", s.kthSmallest(tree(3, 1, 4, null, 2), 4),
                4);
        done();
    }

    // Builds a tree from LeetCode's level-order format (null = no node)
    static TreeNode tree(Integer... v) {
        if (v.length == 0 || v[0] == null) return null;
        TreeNode root = new TreeNode(v[0]);
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        for (int i = 1; i < v.length; ) {
            TreeNode node = queue.remove();
            if (v[i] != null) queue.add(node.left = new TreeNode(v[i]));
            i++;
            if (i < v.length && v[i] != null) queue.add(node.right = new TreeNode(v[i]));
            i++;
        }
        return root;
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
