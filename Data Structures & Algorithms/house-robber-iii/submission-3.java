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
     HashMap<TreeNode,Integer> hm = new HashMap<>();
    int help( TreeNode root){
       if( hm.containsKey(root)) return hm.get(root);
        int take = root.val;
        if( root.left != null){
            take += help(root.left.left)+ help(root.left.right);
        }
        if( root.right != null){
            take += help(root.right.left)+ help(root.right.right);
        }
        take = Math.max( take , help (root.left) +help(root.right));
       hm.put(root , take);
        return take;
    }
   
    public int rob(TreeNode root) {
        hm = new HashMap<>();
       
        hm.put(null , 0);
        return help( root);
        
    }
}