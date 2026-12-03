class Solution {
    Integer[][] dp;
 int solve( int i , int[] nums , int amount){
      if( amount == 0) return 1;
      if( i >= nums.length) return 0;
  
    if( amount < 0) return 0;
  
    if(dp[i][amount] != null) return dp[i][amount];
     
     int take = solve( 0, nums, amount-nums[i]);
     int ntake= solve(i+1 , nums, amount);
     return dp[i][amount] =(take + ntake);
 } 
        public int combinationSum4(int[] nums, int amount) {
        dp = new Integer[nums.length+1][amount+1];
         int ans =solve(0 , nums , amount);
        
         return ans;
        
    }
}

