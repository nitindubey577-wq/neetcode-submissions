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
    boolean  help(TreeNode root , int max , int  min){
        if( root == null)  return true;
        if( root.val <= min || root.val >= max) return false;
        return help( root.left , root.val , min ) &&  help( root.right  , max, root.val );
    }
    public boolean isValidBST(TreeNode root) {
        return help(root , Integer.MAX_VALUE , Integer.MIN_VALUE);
    }
}
