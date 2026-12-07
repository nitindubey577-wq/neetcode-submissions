/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
         if( node == null) return node;
         HashMap<Node,Node> hm = new HashMap<>();
         Queue<Node> q = new LinkedList<>();
         hm.put( node , new Node(node.val));
         q.add(node);
         while( !q.isEmpty()){
           Node curr = q.poll();
           for( Node e : curr.neighbors){
            if(!hm.containsKey(e)){
                  hm.put( e , new Node(e.val));
                  q.add(e);
            }
            hm.get(curr).neighbors.add(hm.get(e));
           } 
         }
        return hm.get(node);
    }
}