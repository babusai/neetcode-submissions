class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean[] dp = new Boolean[s.length() + 1];
        dp[s.length()] = true;
        return wordBreak(s, wordDict, 0, dp);
    }

    private boolean wordBreak(String s, List<String> wordDict, int index, Boolean[] dp) {
        if (dp[index] != null) {
            return dp[index];
        }

        for (String word : wordDict) {
            if (index + word.length() <= s.length()
                && s.substring(index, index + word.length()).equals(word)) {
                if (wordBreak(s, wordDict, index + word.length(), dp)) {
                    return true;
                }
            }
        }

        dp[index] = false;

        return false;
    }
}
