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

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // 1. Điều kiện dừng
        if(root == null) {
            return false;
        }

        // 2. Kiểm tra cây tại node hiện tại
        if(isSameTree(root, subRoot)) {
            return true;
        }

        // 3. Tìm kiếm ở nhánh trái
        if(isSubtree(root.left, subRoot)){
            return true;
        }

        // 4. Tìm kiếm ở nhánh phải
        if(isSubtree(root.right, subRoot)){
            return true;
        }

        // 5. Trả về kết quả
        return false;
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;

        if (p == null || q == null) return false;

        if (p.val != q.val) return false;

        boolean left = isSameTree(p.left, q.left);
        boolean right = isSameTree(p.right, q.right);

        return left && right;
    }
}
