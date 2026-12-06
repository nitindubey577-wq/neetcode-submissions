class Solution {
    int help( int i , int j ,int[][] grid){
         if( i >= grid.length || j >= grid[0].length || i  < 0 || j  <0 ) return 1;
          if( grid[i][j] == -1) return 0;
          if( grid[i][j] == 0) return 1;

          grid[i][j] =-1;
          return  help( i+1 , j , grid) +  help( i , j+1 , grid)+ help( i-1 , j , grid)+ help( i , j-1 , grid);
          
    }
    public int islandPerimeter(int[][] grid) {
          for( int  i=0; i<grid.length; i++){
            for( int j=0; j<grid[0].length; j++){
                if( grid[i][j] == 1) {
                     return  help(  i , j , grid);
                }
            }
          }
          return 0;
    }
}