import java.util.*;

public class BFS {

    static void bfs(int start, List<List<Integer>> g){
        //we need a visited arr and a queue

        boolean [] visited = new boolean[g.size()];
        Queue<Integer> q = new LinkedList<>();

        //add start and mark it as visited
        q.offer(start);
        visited[start]=true;

        while(!q.isEmpty()){
            //poll
            int current = q.poll();

            System.out.println(current);

            //neighbors
            for(int nei : g.get(current)){

                if(!visited[nei]){
                    visited[nei]=true;
                    q.offer(nei);
                }
            }

        }
    }
}
