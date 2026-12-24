class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }

        if (sum % 2 == 1) {
            return false;
        }

        Boolean[][] dp = new Boolean[nums.length][sum / 2 + 1];
        return canPartition(nums, sum / 2, 0, dp);
    }

    public boolean canPartition(int[] nums, int target, int index, Boolean[][] dp) {
        if (index == nums.length) {
            return false;
        }

        if (dp[index][target] != null) {
            return dp[index][target];
        }

        if (target == nums[index]) {
            return true;
        }

        if (nums[index] <= target && canPartition(nums, target - nums[index], index + 1, dp)) {
            // dp[index][target] = true;
            return true;
        }

        dp[index][target] = canPartition(nums, target, index + 1, dp);

        return dp[index][target];
    }
}
