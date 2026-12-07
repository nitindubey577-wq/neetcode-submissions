class Solution {
    public int countComponents(int n, int[][] edges) {
    ArrayList<ArrayList<Integer>> al = new ArrayList<>();
    Queue<Integer> q = new LinkedList<>();
    for(  int i =0; i<n; i++){
         al.add( new ArrayList<>());
    }
    for( int arr[] : edges){
 al.get(arr[1]).add(arr[0]);
 al.get(arr[0]).add(arr[1]);
    }
      boolean[] vis  = new boolean[n];
     int cnt=0;
     for( int i =0; i<n; i++){
     if( vis[i] == false){
        vis[i]=true;
        cnt++;
        q.add(i);
        while( !q.isEmpty()){
             int a = q.remove();
              for( int e : al.get(a)){
                 if( vis[e] == false){
                vis[e] = true;
                q.add(e);
              }
        }
     
        
     }
    }
    }
    return cnt;
    }
}

