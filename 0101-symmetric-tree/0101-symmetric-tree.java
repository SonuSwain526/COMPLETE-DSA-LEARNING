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
    public boolean isSymmetric(TreeNode root) {
        if (root == null || (root.right == null && root.left == null)) return true;
        return check(root.left, root.right);
    }
    boolean check(TreeNode x, TreeNode y) {
        if (x == null || y == null) return false;
        if (x.val != y.val) return false;
        Queue<TreeNode> xq = new LinkedList<>();
        Queue<TreeNode> yq = new LinkedList<>();
        xq.add(x);
        yq.add(y);
        while (!xq.isEmpty() && !yq.isEmpty()) {
            int size = xq.size();
            while (size-- > 0) {
                TreeNode curx = xq.poll();
                TreeNode cury = yq.poll();

                TreeNode curxleft = curx.left;
                TreeNode curxright = curx.right;
                TreeNode curyleft = cury.left;
                TreeNode curyright = cury.right;

                if (curxleft != null && curyright == null || curxleft == null && curyright != null ) return false;
                if (curxright != null && curyleft == null || curxright == null && curyleft != null ) return false;
                
                if ((curxleft != null && curyright != null) && 
                (curxleft.val != curyright.val)) return false;

                if ((curxright != null && curyleft != null) && 
                (curxright.val != curyleft.val)) return false;

                if (curxleft != null) xq.add(curxleft);
                if (curxright != null) xq.add(curxright);
                if (curyright != null) yq.add(curyright);
                if (curyleft != null) yq.add(curyleft);

            }
        }
        return true;
    }
}