class Solution {
    public String longestPalindrome(String s) {
        boolean isPalindrome = isPalindrome(s, 0, s.length() - 1);
        if (isPalindrome) {
            return s;
        }
        String left = longestPalindrome(s, 0, s.length() - 2, 1, 0);
        String right = longestPalindrome(s, 1, s.length() - 1, 0, left.length());
        return left.length() >= right.length() ? left : right;
    }

    private String longestPalindrome(String s, int start, int end, int direction, int limit) {
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{start, end, direction});

        int[] current;

        while (!queue.isEmpty()) {
            current = queue.poll();
            if(current[1] - current[0] + 1 <= limit) {
                return "";
            }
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
