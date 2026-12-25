class Solution {
    public int maxProfit(int[] prices) {
        Integer[][] dp = new Integer[prices.length][prices.length + 1];
        return maxProfit(prices, 0, -1, dp);
    }

    private int maxProfit(int[] prices, int index, int buyIndex, Integer[][] dp) {
        if (index >= prices.length) {
            return 0;
        }

        if (dp[index][buyIndex + 1] != null) {
            return dp[index][buyIndex + 1];
        }

        if (buyIndex == -1) {
            int buy = maxProfit(prices, index + 1, index, dp);
            int dontBuy = maxProfit(prices, index + 1, -1, dp);
            dp[index][buyIndex + 1] = Math.max(buy, dontBuy);
            return dp[index][buyIndex + 1];
        } else {
            int sell = prices[index] - prices[buyIndex] + maxProfit(prices, index + 2, -1, dp);
            int dontSell = maxProfit(prices, index + 1, buyIndex, dp);
            return dp[index][buyIndex + 1] = Math.max(sell, dontSell);
        }
    }
}
