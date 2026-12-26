
import java.util.*;

class NumberOfOperationsToMakeNetworkConnected {
    public int makeConnected(int n, int[][] connections) {

        // Step 1: Check whether enough cables exist
        if (connections.length < n - 1) {
            return -1;
        }

        // Step 2: Build the adjacency list
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        // Each cable connects two computers (undirected graph)
        for (int[] edge : connections) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        // Step 3: Count connected components using DFS
        boolean[] visited = new boolean[n];
        int components = 0;

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                dfs(i, graph, visited);
            }
        }

        // Step 4: Moves needed to connect all components
        return components - 1;
    }

    private void dfs(int node, List<List<Integer>> graph,
                     boolean[] visited) {

        visited[node] = true;

        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, graph, visited);
            }
        }
    }
}
