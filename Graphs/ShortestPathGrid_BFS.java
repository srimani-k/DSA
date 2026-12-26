import java.util.LinkedList;
import java.util.Queue;

public class ShortestPathGrid_BFS {


    int reachableCells(int[][] grid){
        int rows = grid.length;
        int cols = grid[0].length;

        //edge case -> 1. no path as starting one itself is a wall and 2. target one is a wall
        if (grid[0][0] == 1 || grid[rows-1][cols-1]==1) return 1;

        boolean[][] visited =  new boolean[rows][cols];
        Queue<int[]> q = new LinkedList<>();

        q.offer(new int[] {0,0});
        visited[0][0]=true;
        int steps=0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty()){

            int levelSize =  q.size(); //initially 1
            for(int i=0;i<levelSize;i++){
                int[] curr = q.poll();

                //check for answer

                int r=curr[0];
                int c=curr[1];

                if(r==rows-1 && c==cols-1){
                    return steps;
                }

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
            steps++;


        }
        return -1;

    }
}
