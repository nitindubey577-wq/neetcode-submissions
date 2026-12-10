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
    List<Integer> al = new ArrayList<>();
    public void help(TreeNode root){
        if( root == null) return;
      
        help(root.left);
        help(root.right);
           al.add(root.val);
    }
        public List<Integer> postorderTraversal(TreeNode root) {
         help(root);
         return al;
    }
}
 