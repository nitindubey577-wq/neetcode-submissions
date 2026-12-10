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
    int ans=Integer.MIN_VALUE;
     int help(TreeNode root){
        if( root== null) return Integer.MIN_VALUE;
        int left = Math.max( help(root.left) , 0);
         int right = Math.max( help(root.right) , 0);
         ans = Math.max( ans, left+ right+ root.val);
         return root.val+ Math.max(left , right);
     }
    public int maxPathSum(TreeNode root) {
        help( root);
        return ans;
    }
}
