class Solution {
    public String longestPalindrome(String s) {

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, s.length() - 1, 1});

        int[] current;

        while (!queue.isEmpty()) {
            current = queue.poll();
            if (isPalindrome(s, current[0], current[1])) {
                return s.substring(current[0], current[1] + 1);
            }
            if (current[2] == 1 && current[0] <= current[1] - 1) {
                queue.offer(new int[]{current[0], current[1] - 1, 1});
            }
            if (current[0] + 1 <= current[1]) {
                queue.offer(new int[]{current[0] + 1, current[1], 0});
            }
        }

        return "";
    }

    private boolean isPalindrome(String s, int start, int end) {
        while (start < end && s.charAt(start) == s.charAt(end)) {
            start++;
            end--;
        }

        return start >= end;
    }    
}
