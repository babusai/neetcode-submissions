class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, List<String>> adjList = new HashMap<>();

        for (List<String> ticket : tickets) {
            adjList.putIfAbsent(ticket.get(0), new ArrayList<>());
            adjList.get(ticket.get(0)).add(ticket.get(1));
        }

        for (List<String> adjacent : adjList.values()) {
            Collections.sort(adjacent, Comparator.reverseOrder());
        }

        int airportCount = adjList.size();

        // Map<String, Integer> inCount = new HashMap<>();
        Map<String, Integer> outCount = new HashMap<>();

        for (Map.Entry<String, List<String>> adjEntry : adjList.entrySet()) {
            for (String neighbor : adjEntry.getValue()) {
                outCount.put(adjEntry.getKey(), outCount.getOrDefault(adjEntry.getKey(), 0) + 1);
                // inCount.put(neighbor, inCount.getOrDefault(neighbor, 0) + 1);
            }
        }

        List<String> itenerary = new LinkedList<>();
        dfs("JFK", adjList, outCount, itenerary);
        return itenerary;
    }

    private void dfs(String current, Map<String, List<String>> adjList,
        Map<String, Integer> outCount, List<String> itenerary) {
        while (outCount.get(current) != null && !outCount.get(current).equals(0)) {
            outCount.put(current, outCount.get(current) - 1);
            dfs(adjList.get(current).get(outCount.get(current)), adjList, outCount, itenerary);
        }

        itenerary.addFirst(current);
    }
}
