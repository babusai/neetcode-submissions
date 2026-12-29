class Solution {
    public boolean canJump(int[] nums) {

        if(nums.length == 1) {
            return true;
        }
        
        if (nums[0] == 0) {
            return false;
        }

        int start = nums.length - 2;

        while (start > 0) {
            while (start > 0 && nums[start] != 0) {
                start--;
            }
            if (start == 0) {
                return true;
            }

            int index = start;
            while (index >= 0 && index + nums[index] <= start) {
                index--;
            }

            if (index == -1) {
                return false;
            } else if (index == 0) {
                return true;
            } else {
                start = index;
            }
        }

        return true;
    }
}
