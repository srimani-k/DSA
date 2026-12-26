import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BFS_Grid {

    static void bfs(int start, List<List<Integer>> g){

    }

    int reachableCells(int[][] grid){
        int rows = grid.length;
        int cols = grid[0].length;

        //edge case
        if (grid[0][0] == 1) return 0;

        boolean[][] visited =  new boolean[rows][cols];
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[] {0,0});
        visited[0][0]=true;
        int count=0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){
            int[] curr = q.poll();
            count++; //one more cell reached

            int r=curr[0];
            int c=curr[1];
            for(int[] d : dirs){

                int nr = d[0]+r;
                int nc = d[1]+c;

                if(nr>=0 && nr<rows && nc>=0 && nc<cols
                    && grid[nr][nc]==0
                    && !visited[nr][nc]){
                    visited[nr][nc]=true;
                    q.offer(new int[] {nr,nc});
                }
            }

        }
        return count;

    }
}
