class Solution {
    List<List<String>> partitions = new ArrayList<>();
    Boolean[][] palindromes;

    public List<List<String>> partition(String s) {
        if (s.length() == 1) {
            List<String> partition = new ArrayList<>();
            partition.add(s);
            partitions.add(partition);
        } else {
            palindromes = new Boolean[s.length()][s.length()];
            partition(s, 0, new ArrayList<>());
            if (isPalindrome(s, 0, s.length() - 1)) {
                List<String> partition = new ArrayList<>();
                partition.add(s);
                partitions.add(partition);
            }
        }

        return partitions;
    }

    private void partition(String s, int index, List<Integer> indices) {
        if (index == s.length() - 1) {
            return;
        }

        indices.add(index);
        int previousIndex = 0;
        int count = indices.size();
        List<String> partition = new ArrayList<>();
        for (int i : indices) {
            if (!isPalindrome(s, previousIndex, i)) {
                break;
            }
            partition.add(s.substring(previousIndex, i + 1));
            count--;
            previousIndex = i + 1;
        }
        if (count == 0) {
            if (isPalindrome(s, previousIndex, s.length() - 1)) {
                partition.add(s.substring(previousIndex, s.length()));
                partitions.add(partition);
            }
        }
        partition(s, index + 1, indices);
        indices.removeLast();
        partition(s, index + 1, indices);
    }

    private boolean isPalindrome(String s, int start, int end) {
        if (palindromes[start][end] != null) {
            return palindromes[start][end];
        }
        while (start < end && s.charAt(start) == s.charAt(end)) {
            start++;
            end--;
        }
        palindromes[start][end] = start >= end;
        return palindromes[start][end];
    }
}
