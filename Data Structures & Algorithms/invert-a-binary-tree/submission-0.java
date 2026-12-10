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
 TreeNode help(TreeNode root){
    if( root == null) return null;
 
TreeNode left= help(root.left);
 TreeNode right=help(root.right);
 root.left = right;
 root.right =left;
 return root;
 }
    public TreeNode invertTree(TreeNode root) {
     return   help(root);
        
    }
}
