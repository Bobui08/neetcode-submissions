/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    boolean balanced = true;

    public boolean isBalanced(TreeNode root) {
        dfs(root);
        return balanced;
    }

    public int dfs(TreeNode root) {
        if(root == null) {
            return 0;
        }

        int leftDepth = dfs(root.left);
        int rightDepth = dfs(root.right);

        if(Math.abs(leftDepth - rightDepth) > 1) {
            balanced = false;
        }

        return Math.max(leftDepth,rightDepth) + 1;
    }
}
