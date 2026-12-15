class Solution {
    public String foreignDictionary(String[] words) {
        if (words.length == 1) {
            Set<Character> chars = new HashSet<>();
            String answer = "";
            for (int index = 0; index < words[0].length(); index++) {
                if (!chars.contains(words[0].charAt(index))) {
                    answer = answer + words[0].charAt(index);
                    chars.add(words[0].charAt(index));
                }
            }
            return answer;
        }
        Map<Character, Integer> inDegree = new HashMap<>();
        Map<Character, Set<Character>> adjList = new HashMap<>();

        String string;
        String nextString;

        for (int index = 0; index < words.length - 1; index++) {
            string = words[index];
            nextString = words[index + 1];

            int i = 0;

            while (i < nextString.length() && i < string.length()
                && (string.charAt(i) == nextString.charAt(i)
                    //                    || (adjList.containsKey(string.charAt(i))
                    //                    &&
                    //                    adjList.get(string.charAt(i)).contains(nextString.charAt(i)))
                    )) {
                adjList.putIfAbsent(string.charAt(i), new HashSet<>());
                inDegree.putIfAbsent(string.charAt(i), 0);
                i++;
            }

            if (i < string.length() && i < nextString.length()
                && string.charAt(i) != nextString.charAt(i) && adjList.containsKey(string.charAt(i))
                && adjList.get(string.charAt(i)).contains(nextString.charAt(i))) {
                continue;
            }

            if (i == nextString.length() && i < string.length()) {
                return "";
            } else if (i < string.length() && i < nextString.length()
                && string.charAt(i) != nextString.charAt(i)) {
                adjList.putIfAbsent(string.charAt(i), new HashSet<>());
                // System.out.println(string.charAt(i) + ":" + nextString.charAt(i));
                adjList.get(string.charAt(i)).add(nextString.charAt(i));
                if (!inDegree.containsKey(string.charAt(i))) {
                    inDegree.put(string.charAt(i), 0);
                }
                inDegree.put(
                    nextString.charAt(i), inDegree.getOrDefault(nextString.charAt(i), 0) + 1);
            }

            while (i < string.length() || i < nextString.length()) {
                i++;
                if (i < string.length()) {
                    adjList.putIfAbsent(string.charAt(i), new HashSet<>());
                    inDegree.putIfAbsent(string.charAt(i), 0);
                }
                if (i < nextString.length()) {
                    adjList.putIfAbsent(nextString.charAt(i), new HashSet<>());
                    inDegree.putIfAbsent(nextString.charAt(i), 0);
                }
            }
        }

        // System.out.println(adjList);
        // System.out.println(inDegree);
        Queue<Character> queue = new LinkedList<>();

        for (Map.Entry<Character, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue().equals(0)) {
                queue.offer(entry.getKey());
            }
        }

        StringBuilder answer = new StringBuilder();
        Character ch;
        while (!queue.isEmpty()) {
            ch = queue.poll();
            System.out.println(ch);
            answer.append(ch);
            if (adjList.get(ch) != null) {
                for (Character adj : adjList.get(ch)) {
                    inDegree.put(adj, inDegree.get(adj) - 1);
                    if (inDegree.get(adj).equals(0)) {
                        queue.offer(adj);
                    }
                }
            }
        }

        String result = answer.toString();
        // System.out.println(result);
        if (result.length() != inDegree.size()) {
            // System.out.println("We are here");
            return "";
        }

        return result;
    }
}
