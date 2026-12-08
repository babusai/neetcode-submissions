class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] coursePrerequisites = new ArrayList[numCourses];

        for (int[] prerequisite : prerequisites) {
            if (coursePrerequisites[prerequisite[0]] == null) {
                coursePrerequisites[prerequisite[0]] = new ArrayList<>();
            }
            coursePrerequisites[prerequisite[0]].add(prerequisite[1]);
        }

        boolean[] visited = new boolean[numCourses];
        Set<Integer> currentPath;

        List<Integer> ordered = new ArrayList<>();
        for (int index = 0; index < coursePrerequisites.length; index++) {
            currentPath = new HashSet<>();
            dfs(coursePrerequisites, index, currentPath, visited, ordered);
            if (ordered.isEmpty()) {
                return new int[] {};
            }
        }

        int[] answer = new int[numCourses];

        for (int index = 0; index < numCourses; index++) {
            answer[index] = ordered.get(index);
        }

        return answer;
    }

    private void dfs(List<Integer>[] coursePrerequisites, int index, Set<Integer> currentPath,
        boolean[] visited, List<Integer> ordered) {
        if (currentPath.contains(index)) {
            ordered.clear();
            return;
        }

        currentPath.add(index);

        if (coursePrerequisites[index] != null) {
            for (Integer prerequisite : coursePrerequisites[index]) {
                dfs(coursePrerequisites, prerequisite, currentPath, visited, ordered);
                if (ordered.isEmpty()) {
                    return;
                }
            }
        }
        currentPath.remove(index);
        coursePrerequisites[index] = null;

        if (!visited[index]) {
            visited[index] = true;
            ordered.add(index);
        }
    }
}
