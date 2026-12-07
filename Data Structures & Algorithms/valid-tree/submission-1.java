   class Solution {
     public boolean validTree(int n, int[][]  mat) {
        if (mat.length != n - 1) {
    return false;
} // edge case
        Queue<Integer> q = new LinkedList<>();

         ArrayList<ArrayList<Integer>> al = new ArrayList<>();
         for( int i =0; i<n; i++){
            al.add( new ArrayList<>());
         }
        
          for( int r[] : mat){
            al.get(r[1]).add(r[0]);
             al.get(r[0]).add(r[1]);
           
          }
           boolean[] vis = new boolean[n];
           int  cnt=0;
           q.add(0);
           vis[0] = true;
           while( !q.isEmpty()){
             int a = q.remove();
               cnt++;
             for(  int e : al.get(a)){
                 if( vis[e] == false){
                    vis[e]=true;
                    q.add(e);
                 }
             }
           }
           return cnt==n;
              }
}
