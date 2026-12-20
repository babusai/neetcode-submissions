class Solution {
    public int minCostClimbingStairs(int[] cost) {
        // int[] dp = new int[cost.length];
        // return Math.min(minCostClimbingStairs(cost, 0, dp), minCostClimbingStairs(cost, 1, dp));
        
        int n1 = cost[cost.length - 2];
        int n2 = cost[cost.length - 1];
        
        int minCost = Math.min(n1, n2);

        for(int index = cost.length - 3; index >= 0; index--) {
            minCost = cost[index] + Math.min(n1, n2);
            n2 = n1;
            n1 = minCost;
            // dp[index] = cost[index] + Math.min(dp[index + 1], dp[index + 2]);
        }

        return Math.min(n1, n2);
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
