class Solution {
    public int lengthOfLIS(int[] nums) {
        Integer[][] dp = new Integer[nums.length][nums.length];
        return lengthOfLIS(nums, 0, -1, dp);
    }

    private int lengthOfLIS(int[] nums, int index, int previousIndex, Integer[][] dp) {
        if (index == nums.length) {
            return 0;
        }

        if (previousIndex != -1 && dp[index][previousIndex] != null) {
            return dp[index][previousIndex];
        }

        int pick = 0;
        if (previousIndex == -1 || nums[index] > nums[previousIndex]) {
            pick = 1 + lengthOfLIS(nums, index + 1, index, dp);
        }

        if (previousIndex != -1) {
            dp[index][previousIndex] =
                Math.max(pick, lengthOfLIS(nums, index + 1, previousIndex, dp));
            return dp[index][previousIndex];
        }

        return Math.max(pick, lengthOfLIS(nums, index + 1, previousIndex, dp));
    }
}
