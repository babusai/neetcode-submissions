class Solution {
    public int rob(int[] nums) {
        // Integer[] dp = new Integer[nums.length];
        // return rob(nums, 0, dp);

        if (nums.length == 1) {
            return nums[0];
        }

        // dp[nums.length - 1] = nums[nums.length - 1];
        // dp[nums.length - 2] = Math.max(nums[nums.length - 2], nums[nums.length - 1]);

        int n1 = Math.max(nums[nums.length - 2],nums[nums.length - 1]);
        int n2 = nums[nums.length - 1];

        int max;
        for (int index = nums.length - 3; index >= 0; index--) {
            // dp[index] = Math.max(nums[index] + dp[index + 2], dp[index + 1]);
            max = Math.max(nums[index] + n2, n1);
            n2 = n1;
            n1 = max;
        }

        // return Math.max(dp[0], dp[1]);
        return Math.max(n1, n2);
    }

    // private int rob(int[] nums, int index, Integer[] dp) {
    //     if (index >= nums.length) {
    //         return 0;
    //     }

    //     if (dp[index] != null) {
    //         return dp[index];
    //     }

    //     dp[index] = Math.max(nums[index] + rob(nums, index + 2, dp), rob(nums, index + 1, dp));

    //     return dp[index];
    // }
}
