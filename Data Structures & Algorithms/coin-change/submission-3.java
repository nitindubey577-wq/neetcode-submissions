class Solution {
    Integer[][] dp;
 int solve( int i , int[] nums , int amount){
      if( i >= nums.length) return 100000;
    if( amount == 0) return 0;
    if( amount < 0) return 100000;
  
    if(dp[i][amount] != null) return dp[i][amount];
     
     int take = 1+solve( i, nums, amount-nums[i]);
     int ntake= solve(i+1 , nums, amount);
     return  Math.min(take , ntake);
 } 
    public int coinChange(int[] nums, int amount) {
        dp = new Integer[nums.length+1][amount+1];
         int ans =solve(0 , nums , amount);
         if( ans > 10000) return -1;
         return ans;
        
    }
}

