// LC 98 · Validate Binary Search Tree · Medium
// Run: java ValidateBinarySearchTree.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class ValidateBinarySearchTree {
    // ===== SOLUTION =====
    static class Solution {
        public boolean isValidBST(TreeNode root) {
            return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
        }

        private boolean validate(TreeNode node, long min, long max) {
            if (node == null) {
                return true;
            }

            if (node.val <= min || node.val >= max) {
                return false;
            }

            return validate(node.left, min, node.val)
                && validate(node.right, node.val, max);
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

        check("valid", s.isValidBST(tree(2, 1, 3)),
                true);
        check("wrong child", s.isValidBST(tree(5, 1, 4, null, null, 3, 6)),
                false);
        check("deep node breaks the root", s.isValidBST(tree(5, 4, 6, null, null, 3, 7)),
                false);
        check("duplicates", s.isValidBST(tree(2, 2, 2)),
                false);
        check("Integer.MAX_VALUE", s.isValidBST(tree(Integer.MAX_VALUE)),
                true);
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
