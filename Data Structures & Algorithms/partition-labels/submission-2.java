class Solution {
    public List<Integer> partitionLabels(String s) {
        record Range(int start, int end) {};

        // Map<Character, Range> range = new HashMap<>();
        Map<Character, Integer> charEnd = new HashMap<>();

        // Character ch;
        // Range current;
        // for (int index = 0; index < s.length(); index++) {
        //     ch = s.charAt(index);
        //     if (!range.containsKey(ch)) {
        //         range.put(ch, new Range(index, index));
        //     } else {
        //         current = range.get(ch);
        //         range.put(ch, new Range(current.start, index));
        //     }
        // }

        for (int index = 0; index < s.length(); index++) {
            charEnd.put(s.charAt(index), index);
        }        

        int start = 0;
        int end = 0;

        List<Integer> partitionLabels = new ArrayList<>();
        // for (int index = 0; index < s.length(); index++) {
        //     ch = s.charAt(index);
        //     current = range.get(ch);
        //     if (current.end <= end) {
        //         if (index == end) {
        //             partitionLabels.add(end - start + 1);
        //             start = index + 1;
        //             end = index + 1;
        //         }
        //     } else {
        //         end = current.end;
        //     }
        // }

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
