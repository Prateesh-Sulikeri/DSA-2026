// LC 102 · Binary Tree Level Order Traversal · Medium
// Run: java BinaryTreeLevelOrderTraversal.java   (from "22-Smartsheet-Prep/code/")

import java.util.*;

public class BinaryTreeLevelOrderTraversal {
    // ===== SOLUTION =====
    static class Solution {
        public List<List<Integer>> levelOrder(TreeNode root) {
            Queue<TreeNode> queue = new LinkedList<TreeNode>();
            List<List<Integer>> wrapList = new LinkedList<List<Integer>>();

            if (root == null) return wrapList;

            queue.offer(root);

            while (!queue.isEmpty()) {
                List<Integer> subList = new LinkedList<>();

                int levelNum = queue.size();
                for (int i=0 ; i<levelNum ; i++) {
                    if (queue.peek().left != null)
                        queue.offer(queue.peek().left);
                    if (queue.peek().right != null)
                        queue.offer(queue.peek().right);

                    subList.add(queue.poll().val);
                }
                wrapList.add(subList);
            }

            return wrapList;
        }
    }

    // Given by LeetCode
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode() {}
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // ===== TESTS =====
    public static void main(String[] args) {
        Solution s = new Solution();

        check("example 1", s.levelOrder(tree(3, 9, 20, null, null, 15, 7)),
                List.of(List.of(3), List.of(9, 20), List.of(15, 7)));
        check("single node", s.levelOrder(tree(1)),
                List.of(List.of(1)));
        check("empty tree", s.levelOrder(null),
                List.of());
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
