class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        String word;
        Map<String, List<String>> patterns = new HashMap<>();
        String pattern;
        List<String> words;
        for (int index = 0; index < wordList.size(); index++) {
            word = wordList.get(index);
            for (int i = 0; i < word.length(); i++) {
                pattern = word.substring(0, i) + "*" + word.substring(i + 1);
                if (!patterns.containsKey(pattern)) {
                    words = new ArrayList<>();
                    patterns.put(pattern, words);
                }
                patterns.get(pattern).add(word);
            }
        }

        word = beginWord;
        for (int i = 0; i < word.length(); i++) {
            pattern = word.substring(0, i) + "*" + word.substring(i + 1);
            if (!patterns.containsKey(pattern)) {
                words = new ArrayList<>();
                patterns.put(pattern, words);
            }
            patterns.get(pattern).add(word);
        }

        Set<String> visited = new HashSet<>();
        int ladderLength = 1;
        if (beginWord.equals(endWord)) {
            return ladderLength;
        }
        Queue<String> queue = new LinkedList<>();
        queue.offer(beginWord);
        visited.add(beginWord);
        String current;

        int queueSize;
        while (!queue.isEmpty()) {
            ladderLength++;
            for (int size = queue.size(); size > 0; size--) {
                current = queue.poll();
                for (int i = 0; i < current.length(); i++) {
                    pattern = current.substring(0, i) + "*" + current.substring(i + 1);
                    words = patterns.get(pattern);
                    for (String neighbor : words) {
                        if (!visited.contains(neighbor)) {
                            if (neighbor.equals(endWord)) {
                                return ladderLength;
                            }
                            visited.add(neighbor);
                            queue.offer(neighbor);
                        }
                    }
                }
            }
        }

        return 0;
    }
}
