class Solution {
    private int count;

    public int countSubstrings(String s) {
        for (int index = 0; index < s.length(); index++) {
            countPalindromes(s, index - 1, index + 1);
            countPalindromes(s, index, index + 1);
        }

        return count + s.length();
    }

    private void countPalindromes(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
            count++;
        }
    }
}
