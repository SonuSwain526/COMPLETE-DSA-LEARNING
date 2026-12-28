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
    // int sum = 0;
    public boolean hasPathSum(TreeNode root, int t) {
        if (root == null) return false;

        // sum += root.val;
        // if (sum > t) return false;
        // if (sum == t && root.left == null && root.right == null) return true;
        // boolean b = false;
        // // if (root.left != null) b = hasPathSum(root.left, t);
        // // sum -= root.val;
        // // if (root.right != null) b = b || hasPathSum(root.right, t);
        // b = hasPathSum(root.left, t) || hasPathSum(root.right, t);
        // sum -= root.val;

        int sum = 0;

        return x(root, t, sum);
    }
    public boolean x(TreeNode root, int t, int sum) {
        if (root == null) return false;

        sum += root.val;
        // if (sum > t) return false;
        if (root.left == null && root.right == null) return sum == t;
        boolean b = false;
        if (root.left != null) b = x(root.left, t, sum);
        if (root.right != null) b = b || x(root.right, t, sum);
        // sum -= root.val;

        return b;
    }
}