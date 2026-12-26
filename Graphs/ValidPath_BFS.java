import java.util.*;
public class ValidPath_BFS {

    public static boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        for (int[] e : edges) {
            graph.get(e[0]).add(e[1]);
            graph.get(e[1]).add(e[0]);
        }
        return bfs(graph, source, destination);
    }

    private static boolean bfs(List<List<Integer>> graph, int source, int destination) {
        //what we need - 1.visited arr, 2. create a queue
        boolean[] visited = new boolean[graph.size()];
        Queue<Integer> q = new LinkedList<>();

        //3. put starting vertex into the q, mark it as visited
        q.offer(source);
        visited[source] = true;

        //4.
        while (!q.isEmpty()) {
            //a. remove front from q
            int current = q.poll();

            //b.process/print current
            if(current == destination){
                return true;
            }
            //c.look at all neighbors -->traverse list of vertex
            for (int neighbor : graph.get(current)) {

                // Only visit a neighbor if we haven't visited it before
                if (!visited[neighbor]) {
                    visited[neighbor] = true;   //mark it as visited
                    q.offer(neighbor);        // add it to the q for later processing
                }
            }

        }
        return false;
    }

}

