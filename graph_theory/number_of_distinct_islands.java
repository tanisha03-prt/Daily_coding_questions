package graph_theory;
import java.util.HashSet;
import java.util.Set;

public class number_of_distinct_islands {
    public int num_distinct(int[][] grid){
        int n = grid.length;
        int m = grid[0].length;
        Set<String> set = new HashSet<>();
        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(grid[i][j] == 1){
                    StringBuilder path = new StringBuilder();
                    dfs(i, j, grid, "O", path);
                    set.add(path.toString());
                }
            }
        }
        return set.size();
    }
    private void dfs(int r, int c, int[][] grid, String dir, StringBuilder path) {
        int n = grid.length;
        int m = grid[0].length;
        if (r < 0 || r >= n || c < 0 || c >= m || grid[r][c] != 1) {
            return;
        }
        grid[r][c] = 0;
        path.append(dir);
        dfs(r + 1, c, grid, "D", path);
        dfs(r - 1, c, grid, "U", path);
        dfs(r, c + 1, grid, "R", path);
        dfs(r, c - 1, grid, "L", path);
        path.append("B");
    }
}
