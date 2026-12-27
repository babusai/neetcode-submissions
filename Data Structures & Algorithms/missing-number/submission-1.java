class Solution {
    public int missingNumber(int[] nums) {
        int missingNumber = 0;
        for(int index = 0; index < nums.length; index++) {
            missingNumber = index ^ nums[index] ^ missingNumber;
        }
        return missingNumber ^ nums.length;

        // int sum = 0;
        // for(int num:nums) {
        //     sum += num;
        // }
        // int n = nums.length;
        // return ((n * (n + 1)) / 2) - sum;
    }
}
