class Solution {
    Integer[][][] dp;

    int solve(int i, int amount, int count) {
        if (amount == 0) {
            return count >= 2 ? 1 : 0;
        }

        if (amount < 0 || i > amount) return 0;

        if (dp[i][amount][count] != null) return dp[i][amount][count];

        int take = i * solve(i, amount - i, count + 1);
        int ntake = solve(i + 1, amount, count);

        return dp[i][amount][count] = Math.max(take, ntake);
    }

    public int integerBreak(int n) {
        dp = new Integer[n + 1][n + 1][n + 1];

        return solve(1, n, 0);
    }
}