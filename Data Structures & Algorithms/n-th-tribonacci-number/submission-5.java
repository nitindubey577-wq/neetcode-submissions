  class Solution {
    Integer[] dp;
    int help( int i , int n){
        if(  n < 2 ) return n;
         if(  n == 2 ) return 1;
     if( dp[n] != null) return dp[n];
      return   dp[n]=help(i+1 , n-1)+help(i+2, n-2)+help(i+3, n-3);
         }
      public int tribonacci(int n) {
        dp = new Integer[n+1];
        return help(0 , n);
    }
}
