class Solution {
    public int coinChange(int[] coins, int amount) {
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0);
        return coinChange(coins, amount, dp);
    }

    private int coinChange(int[] coins, int amount, Map<Integer, Integer> dp) {
        if (dp.containsKey(amount)) {
            return dp.get(amount);
        }

        int count = Integer.MAX_VALUE;
        int result;
        for (int coin : coins) {
            if (coin <= amount) {
                result = coinChange(coins, amount - coin, dp);
                if (result != -1) {
                    count = Math.min(count, 1 + result);
                }
            }
        }

        if(count == Integer.MAX_VALUE) {
            count = -1;
        }

        dp.put(amount, count);

        return count;
    }
}
