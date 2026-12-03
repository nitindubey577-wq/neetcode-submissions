class Solution {
    Boolean[][] dp;
boolean solve( int[] nums , int sum , int i){
    if( sum ==0) return true;
    if( i >= nums.length ) return false;
    if( sum < 0) return false;
    if( dp[sum][i] != null ) return dp[sum][i];
    boolean take=  solve(nums  , sum-nums[i] , i+1);
    boolean ntake=  solve(nums  , sum , i+1);
    return dp[sum][i]=take || ntake;
}
    public boolean canPartition(int[] nums) {
     
        int sum=0;
        for ( int e : nums){
            sum = sum +e;
        }
            dp = new Boolean[sum][nums.length+1];
        if( sum % 2 != 0) return false;
     return   solve( nums , sum/2, 0);
    }
}