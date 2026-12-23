class Solution {
    public int coinChange(int[] coins, int amount) {
        Map<Integer, Integer> dp = new HashMap<>();
        dp.put(0, 0);
        return coinChange(coins, amount, dp);
    }

    private int coinChange(int[] coins, int amount, Map<Integer, Integer> dp) {
        Integer count = null;
        // if (amount == 0) {
        //     return 0;
        // }

        if (dp.containsKey(amount)) {
            return dp.get(amount);
        }

        int result;
        for (int coin : coins) {
            if (coin <= amount) {
                if (count != null) {
                    result = coinChange(coins, amount - coin, dp);
                    if (result != -1) {
                        count = Math.min(count, 1 + result);
                    }
                } else {
                    result = coinChange(coins, amount - coin, dp);
                    if (result != -1) {
                        count = 1 + result;
                    }
                }
            }
        }

        dp.put(amount, count == null ? -1 : count);

        return dp.get(amount);
    }
}
