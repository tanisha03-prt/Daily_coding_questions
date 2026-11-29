package backtracking;

import java.util.ArrayList;

public class rat_in_a_maze {
    public ArrayList<String> ratInMaze(int[][] maze) {
        int n = maze.length;
        ArrayList<String> ans = new ArrayList<>();
        if(maze[0][0] == 0 || maze[n-1][n-1] == 0){
            return ans;
        }
        boolean[][] vis = new boolean[n][n];
        solve(0,0,maze,n,"",ans,vis);
        return ans;
    }
    private void solve(int r, int c, int[][] mat, int n, String path, ArrayList<String> ans, boolean[][] vis){
        if (r == n - 1 && c == n - 1) {
                    ans.add(path);
                    return;
                }
                vis[r][c] = true;
                int[] dr = {1,0,0,-1};
                int[] dc = {0,-1,1,0};
                char[] dir = {'D','L','R','U'};
                for(int i=0; i<4; i++){
                    int nr = r + dr[i];
                    int nc = c + dc[i];
                    if (nr >= 0 && nr < n && nc >= 0 && nc < n && 
                                    mat[nr][nc] == 1 && !vis[nr][nc]) {
                                    solve(nr, nc, mat, n, path + dir[i], ans, vis);
            }
        }
                vis[r][c] = false;
    }
}
