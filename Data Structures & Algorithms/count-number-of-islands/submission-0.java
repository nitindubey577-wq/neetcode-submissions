class Solution {
      void help(  int i , int j , char[][] grid){
        if( i >grid.length-1 || j > grid[0].length-1 || i < 0 || j <0 ){
         return ;
        }
        if( grid[i][ j] != '1') return;
        grid[i][j] = '0';
        help(i+1 , j , grid);
        help( i , j+1 , grid);
         help( i , j-1 , grid);
          help( i-1 , j , grid);

      }
    public int numIslands(char[][] grid) {
        int cnt=0;
        for( int i=0; i<grid.length; i++){
            for( int j=0; j<grid[0].length; j++){
                if( grid[i][j]== '1'){
                    help(  i , j , grid);
                    cnt++;
                }
            }
        }
        return cnt;
    }
}
