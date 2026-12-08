class Solution {
    boolean[][] pac,alt;
    void dfs( int i , int j  ,  boolean[][] vis  , int[][] grid ){
        int n = grid.length;
        int m  = grid[0].length;
        if( i < 0 || j <0 || i >= grid.length || j >= grid[0].length ){
            return;
        }
        if( vis[i][j]) return;
        vis[i][j] = true;
        if( i > 0 && grid[i-1][j] >= grid[i][j]) dfs( i-1 , j ,  vis , grid);
        if( i < n-1 && grid[i+1][j] >= grid[i][j]) dfs( i+1 , j ,  vis , grid);
       if(  j > 0 && grid[i][j-1] >= grid[i][j]) dfs( i, j-1 ,  vis , grid);
       if( j < m-1 && grid[i][j+1] >= grid[i][j]) dfs( i , j+1 ,  vis , grid);
    
    }
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int n = heights.length;
        int m = heights[0].length;
        pac = new boolean[n][m];
        alt = new boolean[n][m];
        for( int  i =0; i<n; i++){
            for( int  j=0; j<m; j++){
                if(  i==0 ||  j==0){
                    dfs( i , j , pac , heights );
                }
                if(  i == n-1 || j == m-1){
                    dfs( i  , j ,  alt , heights);
                }
            }
        }
        List<List<Integer>> al = new ArrayList<>();
         for( int  i =0; i<n; i++){
            for( int  j=0; j<m; j++){
                if( pac[i][j] && alt[i][j]) {
                    al.add(Arrays.asList(i, j));
                }
    }
}
return al;
    }
    }
