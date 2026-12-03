 class Solution {
    Integer[] dp;
    int help( int i , int n , int[] cost){
         if( i > n ) return 0;
     if( dp[i] != null) return dp[i];
      return  dp[i]= cost[i]+Math.min(   help(i+1 , n, cost) , help(i+2, n, cost) );
         }

    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length-1;
        dp = new Integer[n+1];
        return Math.min(help(0 , n ,cost ) , help(1 , n ,cost ));
    }
}
