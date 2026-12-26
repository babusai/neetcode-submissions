class Solution {
    public int minDistance(String word1, String word2) {
        Integer[][] dp = new Integer[word1.length()][word2.length()];
        return minDistance(word1, word2, 0, 0, dp);
    }

    private int minDistance(String word1, String word2, int i, int j, Integer[][] dp) {

        if(j == word2.length()) {
            return word1.length() - i;
        }

        if(i == word1.length()) {
            return word2.length() - j;
        }

        if(dp[i][j] != null) {
            return dp[i][j];
        }

        if(word1.charAt(i) == word2.charAt(j)) {
            return minDistance(word1, word2, i + 1, j + 1, dp);
        }

        int delete = minDistance(word1, word2, i + 1, j, dp);
        int insert = minDistance(word1, word2, i, j + 1, dp);
        int replace = minDistance(word1, word2, i + 1, j + 1, dp);

        dp[i][j] = 1 + Math.min(delete, Math.min(insert, replace));

        return dp[i][j];
    }
}
