class Solution {
     int help(  int i , int j , int[][] grid){
        if( i >grid.length-1 || j > grid[0].length-1 || i < 0 || j <0 ){
         return 0;
        }
        if( grid[i][ j] != 1) return 0;
        grid[i][j] = 0;
   return   1+ (help(i+1 , j , grid) +help( i , j+1 , grid) + help( i , j-1 , grid) +help( i-1 , j , grid));

      }
    public int maxAreaOfIsland(int[][] grid) {
         int ans=0;
        for( int i=0; i<grid.length; i++){
            for( int j=0; j<grid[0].length; j++){
                if( grid[i][j]== 1){
                  ans = Math.max( ans, help(  i , j , grid));
                    
                }
            }
        }
        return ans;
    }
}
