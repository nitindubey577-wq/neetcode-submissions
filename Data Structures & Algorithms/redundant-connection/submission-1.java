  class Solution {
    public int[] findRedundantConnection(int[][] edges) {
    ArrayList<ArrayList<Integer>> al = new ArrayList<>();
    int n = edges.length;
      for(  int i =0; i<=n; i++){
         al.add( new ArrayList<>());
    }
    for( int[] arr : edges){
    Queue<Integer> q = new LinkedList<>();
    boolean[] vis  = new boolean[n+1];
    int  u = arr[0];
    int  v = arr[1];
        q.add(u);
        vis[u] = true;
        while( !q.isEmpty()){
             int a = q.remove();
              for( int e : al.get(a)){
                if( e == v) return arr;
                 if( vis[e] == false){
                vis[e] = true;
                q.add(e);
              }   
     }
    }
   
 al.get(arr[0]).add(arr[1]);
   al.get(arr[1]).add(arr[0]);
    }
  
    return  new int[0];
    }
  }


