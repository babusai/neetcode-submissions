class Solution {
    public int rob(int[] nums) {
        Integer[] dp = new Integer[nums.length];
        return rob(nums, 0, dp);
    }

    private int rob(int[] nums, int index, Integer[] dp) {
        if (index >= nums.length) {
            return 0;
        }

        if (dp[index] != null) {
            return dp[index];
        }

        dp[index] = Math.max(nums[index] + rob(nums, index + 2, dp), rob(nums, index + 1, dp));

        return dp[index];
    }
}
