class Solution {
    public List<Integer> partitionLabels(String s) {
        record Range(int start, int end) {}
        ;

        Map<Character, Range> range = new HashMap<>();

        Character ch;
        Range current;
        for (int index = 0; index < s.length(); index++) {
            ch = s.charAt(index);
            if (!range.containsKey(ch)) {
                range.put(ch, new Range(index, index));
            } else {
                current = range.get(ch);
                range.put(ch, new Range(current.start, index));
            }
        }

        int start = 0;
        int end = 0;

        List<Integer> partitionLabels = new ArrayList<>();
        for (int index = 0; index < s.length(); index++) {
            ch = s.charAt(index);
            current = range.get(ch);
            if (current.end <= end) {
                if (index == end) {
                    partitionLabels.add(end - start + 1);
                    start = index + 1;
                    end = index + 1;
                }
            } else {
                end = current.end;
            }
        }

        return partitionLabels;
    }
}
