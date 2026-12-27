import java.util.*;
public class FindEventualSafeStates_802 {

    int[] state;

    boolean dfs(int node, int[][] graph) {

        state[node] = 1; // Currently in recursion path

        for (int neighbor : graph[node]) {

            if (state[neighbor] == 1) {
                return false; // Cycle detected -> unsafe
            }

            if (state[neighbor] == 0) {
                if (!dfs(neighbor, graph)) {
                    return false; // Unsafe neighbour -> current node unsafe
                }
            }

            if (state[neighbor] == 2) {
                continue; // Already confirmed safe
            }
        }

        state[node] = 2; // All neighbours are safe
        return true;
    }

    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;
        state = new int[n];

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            if (state[i] == 0) {
                dfs(i, graph);
            }

            if (state[i] == 2) {
                result.add(i);
            }
        }

        return result;
    }
}
