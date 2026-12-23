class Solution {
    public int maxProduct(int[] nums) {
        int globalMaxProduct = nums[0];
        int currentMax = nums[0];
        int currentMin = nums[0];
        for (int index = 1; index < nums.length; index++) {
            int temp1 = nums[index] * currentMax;
            int temp2 = nums[index] * currentMin;
            currentMax = Math.max(nums[index], Math.max(temp1, temp2));
            currentMin = Math.min(nums[index], Math.min(temp1, temp2));
            globalMaxProduct = Math.max(globalMaxProduct, currentMax);
        }

        return globalMaxProduct;
    }
}
