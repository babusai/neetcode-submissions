class Solution {

    public int numDecodings(String s) {
        Integer[] dp = new Integer[s.length()];
        return numDecodings(s, 0, dp);
    }

    private int numDecodings(String s, int index, Integer[] dp) {
        if (index == s.length()) {
            return 1;
        }

        if(dp[index] != null) {
            return dp[index];
        }

        int numDecodings = 0;
        int digit = s.charAt(index) - '0';
        if (digit >= 1 && digit <= 9) {
            numDecodings = numDecodings(s, index + 1, dp);
            if (index < s.length() - 1) {
                int nextDigit = s.charAt(index + 1) - '0';
                if (digit == 1 || (digit == 2 && nextDigit <= 6)) {
                    numDecodings = numDecodings + numDecodings(s, index + 2, dp);
                }
            }            
        }

        dp[index] = numDecodings;

        return dp[index];
    }
}
