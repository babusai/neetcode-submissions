class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        Integer[][] dp = new Integer[text1.length()][text2.length()];
        return longestCommonSubsequence(text1, text2, 0, 0, dp);
    }

    private int longestCommonSubsequence(
        String text1, String text2, int first, int second, Integer[][] dp) {
        if (first == text1.length() || second == text2.length()) {
            return 0;
        }

        if (dp[first][second] != null) {
            return dp[first][second];
        }

        int part1 = 0;
        if (text1.charAt(first) == text2.charAt(second)) {
            part1 = 1 + longestCommonSubsequence(text1, text2, first + 1, second + 1, dp);
            dp[first][second] = part1;
            return part1;    
        }

        int part2 = longestCommonSubsequence(text1, text2, first, second + 1, dp);
        int part3 = longestCommonSubsequence(text1, text2, first + 1, second, dp);

        // dp[first][second] = Math.max(part1, Math.max(part2, part3));
        dp[first][second] = Math.max(part2, part3);
        return dp[first][second];
    }
}
