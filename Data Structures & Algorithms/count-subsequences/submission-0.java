class Solution {
    public int numDistinct(String s, String t) {
        if(t.length() > s.length()) {
            return 0;
        }

        Integer[][] dp = new Integer[s.length()][t.length()];
        return numDistinct(s, t, 0, 0, dp);
    }

    private int numDistinct(String s, String t, int source, int target, Integer[][] dp) {

        if(target == t.length()) {
            return 1;
        }

        if(source == s.length()) {
            return 0;
        }

        if(dp[source][target] != null) {
            return dp[source][target];
        }

        int pick = 0;
        if(t.charAt(target) == s.charAt(source)) {
            pick = numDistinct(s, t, source + 1, target + 1, dp);
        }

        int notPick = numDistinct(s, t, source + 1, target, dp);

        dp[source][target] = pick + notPick;
        return dp[source][target]; 
    }
}
