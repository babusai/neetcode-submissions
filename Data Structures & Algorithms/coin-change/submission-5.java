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

        Integer count = null;
        int result;
        for (int coin : coins) {
            if (coin <= amount) {
                result = coinChange(coins, amount - coin, dp);
                if (result != -1) {
                    count = Math.min(count != null ? count : Integer.MAX_VALUE, 1 + result);
                }
            }
        }

        dp.put(amount, count == null ? -1 : count);

        return dp.get(amount);
    }
}
