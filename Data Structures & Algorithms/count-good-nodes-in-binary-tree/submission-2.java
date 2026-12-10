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
    int ans =0;
     void help( TreeNode root  ,  int  max){
        if( root == null) return;
       // if( root.left == null && root.right== null) ans++;
        if( root.val >= max ) {
            max = root.val;
            ans++;
        }
         help(  root.left , max);
         help(root.right , max);
     }
    public int goodNodes(TreeNode root) {
        help( root , -110);
        return ans;
    }
}
