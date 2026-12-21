class Solution {

    public int rob(int[] nums) {
        if(nums.length == 1) {
            return nums[0];
        }
        Integer[] dp = new Integer[nums.length];
        int second = rob(nums, 1, nums.length, dp);
        dp = new Integer[nums.length];
        int first = rob(nums, 0, nums.length - 1, dp);

        return Math.max(first, second);
    }

    private int rob(int[] nums, int index, int end, Integer[] dp) {

        if(index >= end) {
            return 0;
        }

        if(dp[index] != null) {
            return dp[index];
        }

        int taken = nums[index] + rob(nums, index + 2, end, dp);
        int notTaken = rob(nums, index + 1, end, dp);

        dp[index] = Math.max(taken, notTaken);

        return dp[index];

    }

}
