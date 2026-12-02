class Solution {
    Integer[] dp;
    int help( int i , int n){
        if( i == n ) return 1;
         if( i > n ) return 0;
     if( dp[i] != null) return dp[i];
      return   dp[i]=help(i+1 , n)+help(i+2, n);
         }
    public int climbStairs(int n) {
        dp = new Integer[n+1];
        return help(0 , n);
    }
}
