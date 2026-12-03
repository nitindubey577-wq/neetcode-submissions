class Solution {
    Integer[] dp;
 int solve( int i , int[] nums , int n){
    if( i >= n) return 0;
     if(dp[i] != null) return dp[i];
     int take = nums[i]+ solve( i+2, nums , n);
     int ntake= solve(i+1 , nums , n  );
     return dp[i] = Math.max( take , ntake);
 } 
    public int rob(int[] nums) {
        if( nums.length==1) return nums[0];
        dp = new Integer[nums.length+1];
          int a = solve(0, nums, nums.length - 1);

        dp = new Integer[nums.length + 1];
        int b = solve(1, nums, nums.length);
return Math.max( a, b);
        
    }
}