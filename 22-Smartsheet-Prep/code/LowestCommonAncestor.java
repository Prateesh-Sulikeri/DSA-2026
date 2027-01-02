// LC 236 · Lowest Common Ancestor of a Binary Tree · Medium
// Run: java LowestCommonAncestor.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class LowestCommonAncestor {
    // ===== SOLUTION =====
    static class Solution {
        public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
            return null; // TODO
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
        TreeNode root = tree(3, 5, 1, 6, 2, 0, 8, null, null, 7, 4);

        check("one on each side", value(s.lowestCommonAncestor(root, find(root, 5), find(root, 1))),
                3);
        check("one is the parent of the other", value(s.lowestCommonAncestor(root, find(root, 5), find(root, 4))),
                5);
        check("both deep on the same side", value(s.lowestCommonAncestor(root, find(root, 6), find(root, 4))),
                5);
        check("deep, on different sides", value(s.lowestCommonAncestor(root, find(root, 7), find(root, 8))),
                3);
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

    static TreeNode find(TreeNode node, int val) {
        if (node == null || node.val == val) return node;
        TreeNode left = find(node.left, val);
        return left != null ? left : find(node.right, val);
    }

    static Integer value(TreeNode node) { return node == null ? null : node.val; }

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
