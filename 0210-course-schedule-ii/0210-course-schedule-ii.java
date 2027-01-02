class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        // 1. Build adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
        }

        // 2. Calculate indegree
        int[] indegree = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            for (int neighbour : adj.get(i)) {
                indegree[neighbour]++;
            }
        }

        // 3. Add zero-indegree nodes to queue
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0) {
                q.add(i);
            }
        }

        // 4. Process queue
        int[] result = new int[numCourses];
        int index = 0;

        while (!q.isEmpty()) {
            int node = q.poll();

            result[index++] = node;

            for (int neighbour : adj.get(node)) {
                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    q.add(neighbour);
                }
            }
        }

        // 5. Check for cycle
        if (index != numCourses) {
            return new int[0];
        }

        return result;
    }
}