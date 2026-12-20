class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp = new int[cost.length];
        dp[cost.length - 1] = cost[cost.length - 1];
        dp[cost.length - 2] = cost[cost.length - 2];
        
        for(int index = cost.length - 3; index >= 0; index--) {
            dp[index] = cost[index] + Math.min(dp[index + 1], dp[index + 2]);
        }

        return Math.min(dp[0], dp[1]);
        // return Math.min(minCostClimbingStairs(cost, 0, dp), minCostClimbingStairs(cost, 1, dp));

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
