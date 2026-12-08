class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<Integer>[] coursePreRequisites = new ArrayList[numCourses];

        for (int[] prerequisite : prerequisites) {
            if (coursePreRequisites[prerequisite[0]] == null) {
                coursePreRequisites[prerequisite[0]] = new ArrayList<>();
            }
            coursePreRequisites[prerequisite[0]].add(prerequisite[1]);
        }

        Set<Integer> visited;
        for (int index = 0; index < coursePreRequisites.length; index++) {
            visited = new HashSet<>();
            if (!dfs(coursePreRequisites, index, visited)) {
                return false;
            }
        }

        return true;
    }

    private boolean dfs(List<Integer>[] coursePreRequisites, int index, Set<Integer> visited) {

        if(coursePreRequisites[index] == null) {
            return true;
        }
        
        if (visited.contains(index)) {
            return false;
        }

        visited.add(index);

        if (coursePreRequisites[index] != null) {
            for (Integer prerequisite : coursePreRequisites[index]) {
                if (!dfs(coursePreRequisites, prerequisite, visited)) {
                    return false;
                }
            }
            coursePreRequisites[index] = null;
        }

        return true;
    }
}
