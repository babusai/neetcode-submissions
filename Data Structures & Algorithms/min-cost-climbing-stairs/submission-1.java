class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        return Math.min(minCostClimbingStairs(cost, 0, dp), minCostClimbingStairs(cost, 1, dp));
    }

    private int minCostClimbingStairs(int[] cost, int index, int[] dp) {
        if (index >= cost.length) {
            return 0;
        }

        if (dp[index] != 0) {
            return dp[index];
        }

        dp[index] = cost[index]
            + Math.min(minCostClimbingStairs(cost, index + 1, dp),
                minCostClimbingStairs(cost, index + 2, dp));

        return dp[index];
    }
}
