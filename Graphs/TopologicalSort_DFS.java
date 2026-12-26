import java.util.*;

public class TopologicalSort_DFS {

        static boolean dfs(int node, List<List<Integer>> adj, int[] state, Stack<Integer> stack) {

            // 1. Mark as currently visiting
            state[node] = 1;

            // 2. Explore neighbours
            for (int neighbor : adj.get(node)) {

                // Cycle detected
                if (state[neighbor] == 1) {
                    return false;
                }

                // Visit unvisited neighbour
                if (state[neighbor] == 0) {
                    if (!dfs(neighbor, adj, state, stack)) {
                        return false;
                    }
                }

                // state == 2: Already processed, skip
            }

            // 3. Mark as completely processed
            state[node] = 2;

            // 4. Store in finishing order
            stack.push(node);

            return true;
        }

        static List<Integer> topoSort(int V, List<List<Integer>> adj) {

            int[] state = new int[V];

            Stack<Integer> stack = new Stack<>();

            // Handle disconnected components
            for (int i = 0; i < V; i++) {

                if (state[i] == 0) {

                    if (!dfs(i, adj, state, stack)) {
                        return new ArrayList<>();
                    }
                }
            }

            // Pop stack to get topological ordering
            List<Integer> result = new ArrayList<>();

            while (!stack.isEmpty()) {
                result.add(stack.pop());
            }

            return result;
        }

        public static void main(String[] args) {

            int V = 5;

            List<List<Integer>> adj = new ArrayList<>();

            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            // A=0, B=1, C=2, D=3, E=4

            adj.get(0).add(2); // A -> C
            adj.get(0).add(1); // A -> B
            adj.get(1).add(3); // B -> D
            adj.get(2).add(3); // C -> D
            adj.get(2).add(4); // C -> E
            adj.get(3).add(4); // D -> E

            List<Integer> result = topoSort(V, adj);

            if (result.isEmpty()) {
                System.out.println("Cycle detected!");
            } else {
                System.out.println("Topological Order:");

                for (int node : result) {
                    System.out.print((char)('A' + node) + " ");
                }
            }
        }
    }
