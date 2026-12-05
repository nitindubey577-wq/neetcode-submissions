class Solution {
    Integer[][] dp;
    int help(  int i  , int prev , int[] nums){
        if( i >= nums.length) return 0;
        int take =0;
        if( dp[i][prev+1] != null) return dp[i][prev+1];
      if(  prev == -1 || nums[i] > nums[prev]){
     take = 1+  help(  i+1  , i , nums );
      }
      int   ntake =  help(  i+1  , prev , nums);
      return dp[i][prev+1]=  Math.max(take , ntake);
    }
    public int lengthOfLIS(int[] nums) {
        dp = new Integer[nums.length+1][nums.length+1];
        return  help( 0 , -1 , nums);
        
    }
}
