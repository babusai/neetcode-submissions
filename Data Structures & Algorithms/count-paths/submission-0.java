class Solution {
    public int uniquePaths(int m, int n) {
        return uniquePaths(m - 1, n - 1, new Integer[m][n]);
    }

    private int uniquePaths(int m, int n, Integer[][] dp) {
        
        if(m < 0 || n < 0) {
            return 0;
        }
        
        if(m == 0 && n == 0) {
            return 1;
        }

        if(dp[m][n] != null) {
            return dp[m][n];
        }

        dp[m][n] = uniquePaths(m, n - 1, dp) + uniquePaths(m - 1, n, dp);

        return dp[m][n];
    }
}
