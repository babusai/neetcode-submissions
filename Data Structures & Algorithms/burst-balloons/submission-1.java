class Solution {
    public int maxCoins(int[] nums) {
        Integer[][] dp = new Integer[nums.length][nums.length];
        return maxCoins(nums, 0, nums.length - 1, dp);
    }

    private int maxCoins(int[] nums, int start, int end, Integer[][] dp) {

        if(dp[start][end] != null) {
            return dp[start][end];
        }

        int left;
        if(start > 0) {
            left = nums[start - 1];
        } else {
            left = 1;
        }

        int right;
        if(end < nums.length - 1) {
            right = nums[end + 1];
        } else {
            right = 1;
        }

        int max = 0;
        for(int index = start; index <= end; index++) {
            int first = 0;
            if(start <= index - 1) {
                first = maxCoins(nums, start, index - 1, dp);
            }

            int second = 0;
            if(index + 1 <= end) {
                second = maxCoins(nums, index + 1, end, dp);
            }

            max = Math.max(max, first + second + (left * nums[index] * right));            
        }

        dp[start][end] = max;

        return max;
    }
}
