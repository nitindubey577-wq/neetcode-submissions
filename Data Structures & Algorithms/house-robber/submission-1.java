class Solution {
    Integer[] dp;
 int solve( int i , int[] nums){
    if( i >= nums.length) return 0;
     if(dp[i] != null) return dp[i];
     int take = nums[i]+ solve( i+2, nums);
     int ntake= solve(i+1 , nums);
     return dp[i] = Math.max( take , ntake);
 } 
    public int rob(int[] nums) {
        dp = new Integer[nums.length+1];
        return solve(0 , nums);
        
    }
}
