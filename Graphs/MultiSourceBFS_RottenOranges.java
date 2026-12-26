import java.util.LinkedList;
import java.util.Queue;

public class MultiSourceBFS_RottenOranges {

    int orangesRotting(int[][] grid){

        int rows=grid.length;
        int cols=grid[0].length;

        int fresh=0;
        Queue<int[]> q=new LinkedList<>();
        boolean[][] visited =  new boolean[rows][cols];


        //loop through the grid and add each 2 to the q
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                    visited[i][j]=true;

                }
                if(grid[i][j]==1){
                    fresh++;
                }

            }
        }

        int steps=0;
        int[][] dirs = {{1,0},{-1,0},{0,1},{0,-1}};

        while(!q.isEmpty() && fresh>0){

            int levelSize =  q.size(); //initially 1
            for(int i=0;i<levelSize;i++){
                int[] curr = q.poll();

                //check for answer

                int r=curr[0];
                int c=curr[1];



                for(int[] d : dirs){

                    int nr = d[0]+r;
                    int nc = d[1]+c;

                    if(nr>=0 && nr<rows && nc>=0 && nc<cols
                            && grid[nr][nc]==1
                            && !visited[nr][nc]){
                        visited[nr][nc]=true;
                        fresh--; //just rotted
                        q.offer(new int[] {nr,nc});
                    }
                }
            }
            steps++;


        }
        return fresh==0 ? steps : -1;

    }
}
