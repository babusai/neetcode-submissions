class Solution {
    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int max = nums[0];
        for (int index = 1; index < nums.length; index++) {
            currentSum = Math.max(currentSum + nums[index], nums[index]);
            max = Math.max(max, currentSum);
        }
        return max;
    }
}
