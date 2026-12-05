class Solution {
    int[][] dp;

    int solve(int[][] nums, int n, int m, int i, int j) {

        if (i >= n || j >= m) {
            return 0;
        }

        if (nums[i][j] == 1) return 0;

        if (i == n - 1 && j == m - 1) {
            return 1;
        }

        if (dp[i][j] != -1) return dp[i][j];

        return dp[i][j] =
                solve(nums, n, m, i + 1, j) +
                solve(nums, n, m, i, j + 1);
    }

    public int uniquePathsWithObstacles(int[][] nums) {

        int n = nums.length;
        int m = nums[0].length;

        dp = new int[n][m];

        for (int[] rows : dp)
            Arrays.fill(rows, -1);

        return solve(nums, n, m, 0, 0);
    }
}