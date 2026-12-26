class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        if (s3.length() != s1.length() + s2.length()) {
            return false;
        }
        Boolean[][] dp = new Boolean[s1.length() + 1][s2.length() + 1];
        return isInterleave(s1, s2, s3, 0, 0, dp);
    }

    private boolean isInterleave(
        String s1, String s2, String s3, int first, int second, Boolean[][] dp) {
        if (first == s1.length() && second == s2.length()) {
            return true;
        }

        if (dp[first][second] != null) {
            return dp[first][second];
        }

        if (first != s1.length() && second == s2.length()) {
            dp[first][second] = s3.substring(first + second).equals(s1.substring(first));
            return dp[first][second];
        }

        if (second != s2.length() && first == s1.length()) {
            dp[first][second] = s3.substring(first + second).equals(s2.substring(second));
            return dp[first][second];
        }

        if (s1.charAt(first) == s3.charAt(first + second)
            && isInterleave(s1, s2, s3, first + 1, second, dp)) {
            return true;
        } else if (s2.charAt(second) == s3.charAt(first + second)
            && isInterleave(s1, s2, s3, first, second + 1, dp)) {
            return true;
        }

        dp[first][second] = false;

        return false;
    }
}
