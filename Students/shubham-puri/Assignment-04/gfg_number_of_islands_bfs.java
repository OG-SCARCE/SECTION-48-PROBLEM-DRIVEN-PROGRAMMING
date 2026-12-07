import java.util.*;

class Solution {
    public int countIslands(char[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        boolean[][] vis = new boolean[n][m];
        int count = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 'L' && !vis[i][j]) {
                    count++;
                    bfs(grid, vis, i, j);
                }
            }
        }
        return count;
    }

    private void bfs(char[][] grid, boolean[][] vis, int r, int c) {
        int n = grid.length;
        int m = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{r, c});
        vis[r][c] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    int nr = cur[0] + dr;
                    int nc = cur[1] + dc;
                    if (nr >= 0 && nr < n && nc >= 0 && nc < m
                            && grid[nr][nc] == 'L' && !vis[nr][nc]) {
                        vis[nr][nc] = true;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
        }
    }
}
