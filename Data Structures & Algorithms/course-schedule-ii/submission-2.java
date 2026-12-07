
    class Solution {
      public int[] findOrder(int numCourses, int[][] mat) {
        Queue<Integer> q = new LinkedList<>();
         ArrayList<ArrayList<Integer>> al = new ArrayList<>();
         for( int i =0; i<numCourses; i++){
            al.add( new ArrayList<>());
         }
          int[] ind = new int[numCourses];
          int[] ans = new int[numCourses];
          for( int r[] : mat){
            al.get(r[1]).add(r[0]);
            ind[r[0]]++;
          }
           for ( int i =0; i<ind.length; i++ ){
            if(  ind[i] == 0) {
                q.add( i);
                            }
           }
           int  j=0;
           while( !q.isEmpty()){
             int a = q.remove();
             ans[j++]=a;
             for(  int e : al.get(a)){
                ind[e]--;
                if( ind[e] == 0){
                    q.add(e);
                }
             }
           }
          return j == numCourses ? ans : new int[0];
              }
}

