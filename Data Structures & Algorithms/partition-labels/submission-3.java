class Solution {
    public List<Integer> partitionLabels(String s) {

        Map<Character, Integer> charEnd = new HashMap<>();

        for (int index = 0; index < s.length(); index++) {
            charEnd.put(s.charAt(index), index);
        }        

        int start = 0;
        int end = 0;

        List<Integer> partitionLabels = new ArrayList<>();

        Integer current;
        Character ch;
        for (int index = 0; index < s.length(); index++) {
            ch = s.charAt(index);
            current = charEnd.get(ch);
            if (current > end) {
                end = current;
            } else if (index == end) {
                partitionLabels.add(end - start + 1);
                start = index + 1;
                end = index + 1;
            }
        }        

        return partitionLabels;
    }
}
