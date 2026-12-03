package backtracking;
import java.util.ArrayList;

public class rat_in_a_maze {
    public ArrayList<String> findPath(int[][] mat) {
        int n = mat.length;
        ArrayList<String> ans = new ArrayList<>();
        boolean[][] vis = new boolean[n][n];
        if (mat[0][0] == 0) {
            return ans;
        }
        solve(0, 0, mat, n, ans, "", vis);
        return ans;
    }

    private void solve(int i, int j, int[][] mat, int n,ArrayList<String> ans, String move,boolean[][] vis) {
        if (i == n - 1 && j == n - 1) {
            ans.add(move);
            return;
        }

        // DOWN
        if (i + 1 < n && !vis[i + 1][j] && mat[i + 1][j] == 1) {
            vis[i][j] = true;
            solve(i + 1, j, mat, n, ans, move + "D", vis);
            vis[i][j] = false;
        }

        // LEFT
        if (j - 1 >= 0 && !vis[i][j - 1] && mat[i][j - 1] == 1) {
            vis[i][j] = true;
            solve(i, j - 1, mat, n, ans, move + "L", vis);
            vis[i][j] = false;
        }

        // RIGHT
        if (j + 1 < n && !vis[i][j + 1] && mat[i][j + 1] == 1) {
            vis[i][j] = true;
            solve(i, j + 1, mat, n, ans, move + "R", vis);
            vis[i][j] = false;
        }

        // UP
        if (i - 1 >= 0 && !vis[i - 1][j] && mat[i - 1][j] == 1) {
            vis[i][j] = true;
            solve(i - 1, j, mat, n, ans, move + "U", vis);
            vis[i][j] = false;
        }
    }
}
