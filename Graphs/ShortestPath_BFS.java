import java.util.*;

public class ShortestPath_BFS {

    static int bfs(int n, List<List<Integer>> g, int source, int destination) {
        //we need a visited arr and a queue

        boolean[] visited = new boolean[g.size()];
        Queue<Integer> q = new LinkedList<>();

        //add start and mark it as visited
        q.offer(source);
        visited[source] = true;

        int steps=0;
        while (!q.isEmpty()) {

            //freeze  level
            int levelSize = q.size(); //size of current level q

            for(int i=0;i<levelSize;i++){ //nodes in the current level
                //poll
                int current = q.poll();

                //System.out.println(current); //process
                if(current==destination){
                    return steps;
                }

                //neighbors
                for (int nei : g.get(current)) {

                    if (!visited[nei]) {
                        visited[nei] = true;
                        q.offer(nei);
                    }
                }
            }
            steps++;


        }
        return -1;
    }
}