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
        return chk(root.left, root.right);
    }
    private boolean chk(TreeNode l, TreeNode r){
        if(l==null&&r==null) return true;
        if(l==null) return false;
        if(r==null) return false;
        return l.val==r.val&&chk(l.left, r.right)&&chk(l.right, r.left);
    }
}