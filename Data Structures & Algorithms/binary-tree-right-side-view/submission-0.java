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
    public List<Integer> rightSideView(TreeNode root) {
    Queue<TreeNode> q= new LinkedList<>();
        q.add(root);
        List<Integer> al = new LinkedList<>();
        if( root== null) return al;
        while ( !q.isEmpty()){
             int  size = q.size();
             ArrayList<Integer> cl = new ArrayList<>();
             for( int i =0; i<size; i++){
                TreeNode n = q.remove();
                cl.add(n.val);
                if( n.left != null) q.add(n.left);
                 if( n.right != null) q.add(n.right);
            
             }
             al.add(cl.get(cl.size()-1));
        }
        return al;
    }
}