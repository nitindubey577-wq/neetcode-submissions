
        class Solution {
    int[][] dp;

    int solve(int[][] nums, int n, int m, int i, int j) {
   if (i >= n || j >= m) return Integer.MAX_VALUE;

        if (i == n - 1 && j == m - 1) return nums[i][j];
       

       if (dp[i][j] != -1) return dp[i][j];

        return dp[i][j] = nums[i][j]+ Math.min(solve(nums, n, m, i + 1, j) ,
                solve(nums, n, m, i, j + 1));
    }

  public int minPathSum(int[][] nums) {

        int n = nums.length;
        int m = nums[0].length;

        dp = new int[n][m];

        for (int[] rows : dp)
            Arrays.fill(rows, -1);

        return solve(nums, n, m, 0, 0);
    }
}