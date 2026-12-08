class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q = new LinkedList<>();
         int fresh=0;
         int count=0;
          for(  int  i =0; i<grid.length; i++){
            for( int j =0; j<grid[0].length; j++){
                if( grid[i][j]==1) fresh++;
                if(  grid[i][j]==2) {
                    q.add( new int[]{i,j});
                }
            }
          }
          int[][] dir = {{0,1} , {0,-1} , {1,0} , {-1, 0}};
        while( fresh > 0 && !q.isEmpty()){
            int size = q.size();
            for( int i=0; i<size; i++){
                int[] arr  = q.remove();
                 int r = arr[0];
                 int c = arr[1];
                 for ( int[] e : dir){
                    int row   = r + e[0];
                    int col = c + e[1];
                    if( row > -1 && col >-1 && row < grid.length && col < grid[0].length && grid[row][col]==1){
                        grid[row][col]=2;
                        fresh--;
                        q.offer( new int[]{row, col});
            

                    }
                 }

            }
            count++;
        }
        if( fresh > 0) return -1;
        return count;
    }
}
