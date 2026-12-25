class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        Map<Integer, Integer>[] dp = new HashMap[nums.length];
        return findTargetSumWays(nums, target, 0, dp);
    }

    private int findTargetSumWays(int[] nums, int target, int index, Map<Integer, Integer>[] dp) {
        if(index == nums.length) {
            return target == 0 ? 1 : 0;
        }

        if(dp[index] != null && dp[index].containsKey(target)) {
            return dp[index].get(target);
        }

        int plus = findTargetSumWays(nums, target + nums[index], index + 1, dp);
        int minus = findTargetSumWays(nums, target - nums[index], index + 1, dp);

        if(dp[index] == null) {
            dp[index] = new HashMap<>();
        }
        dp[index].put(target,plus + minus); 
        return dp[index].get(target);
    }
}
