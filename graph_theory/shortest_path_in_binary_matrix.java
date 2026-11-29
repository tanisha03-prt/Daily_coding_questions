package graph_theory;

import java.util.LinkedList;
import java.util.Queue;

public class shortest_path_in_binary_matrix {
    class Triplet{
        int row;
        int col;
        int dist;
        Triplet(int row, int col, int dist){
            this.row = row;
            this.col = col;
            this.dist = dist;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1 || grid[n-1][n-1] == 1){
            return -1;
        }
        Queue<Triplet> q = new LinkedList<>();
        q.offer(new Triplet(0,0,1));
        grid[0][0] = 1;
        while(!q.isEmpty()){
            Triplet curr = q.poll();
            int r = curr.row;
            int c = curr.col;
            int dist = curr.dist;
            if (r == n - 1 && c == n - 1) {
                return dist;
            }
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (dr == 0 && dc == 0) continue; // Khud ka cell skip karo
                    
                    int nr = r + dr;
                    int nc = c + dc;
                    
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && grid[nr][nc] == 0) {
                        grid[nr][nc] = 1; // Visited mark karo
                        q.offer(new Triplet(nr, nc, dist + 1));
                    }
                }
            }    
        }
        return -1;
    }
}
