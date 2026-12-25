class Solution {
    public int change(int amount, int[] coins) {
        Integer[][] dp = new Integer[coins.length + 1][amount + 1];
        return change(amount, coins, 0, dp);
    }

    private int change(int amount, int[] coins, int index, Integer[][] dp) {
        if (amount == 0) {
            return 1;
        }

        if (index == coins.length) {
            return 0;
        }

        if (dp[index][amount] != null) {
            return dp[index][amount];
        }

        int count = 0;
        for (int i = index; i < coins.length; i++) {
            if (coins[i] <= amount) {
                count += change(amount - coins[i], coins, i, dp);
            }
        }

        dp[index][amount] = count;

        return count;
    }
}
