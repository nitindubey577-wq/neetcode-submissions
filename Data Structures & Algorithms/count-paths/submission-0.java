
     class Solution {
    Integer[][] dp;
    int ji=0;
    int hi=0;
 int solve( int i , int j ){
    if( i >=  ji ||  j >= hi) return 0;
    if( i== ji-1 && j == hi-1) return 1;

     if(dp[i][j] != null) return dp[i][j];
     int take =  solve( i+1, j);
     int ntake= solve(i , j+1  );
     return dp[i][j] =( take + ntake);
 } 
     public int uniquePaths(int m, int n) {
        ji=m;
        hi=n;
        dp = new Integer[m+1][n+1];
         
     
return solve(0,0);
        
    }
}