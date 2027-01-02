class Solution {
    public int jump(int[] nums) {
        if (nums.length == 1) {
            return 0;
        }

        int left = 0;
        int right = 0;

        int max = -1;
        int jumps = 0;
        while (max < nums.length - 1) {
            for (int start = left; start <= right; start++) {
                max = Math.max(max, start + nums[start]);
                if (max >= nums.length - 1) {
                    break;
                }
            }
            jumps++;
            left = right + 1;
            right = max;
        }

        return jumps;
    }
}
