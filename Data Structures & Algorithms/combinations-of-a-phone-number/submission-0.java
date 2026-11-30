class Solution {
    List<String> letterCombinations = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return letterCombinations;
        }

        String[] mappings = new String[8];
        mappings[0] = "abc";
        mappings[1] = "def";
        mappings[2] = "ghi";
        mappings[3] = "jkl";
        mappings[4] = "mno";
        mappings[5] = "pqrs";
        mappings[6] = "tuv";
        mappings[7] = "wxyz";
        letterCombinations(digits, 0, mappings, "");
        return letterCombinations;
    }

    private void letterCombinations(String digits, int index, String[] mappings, String current) {
        if (index == digits.length()) {
            letterCombinations.add(current);
            return;
        }

        String choices = mappings[digits.charAt(index) - '2'];

        for (int charIndex = 0; charIndex < choices.length(); charIndex++) {
            letterCombinations(digits, index + 1, mappings, current + choices.charAt(charIndex));
        }
    }
}
