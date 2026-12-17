// 980. Unique Paths III
// https://leetcode.com/problems/unique-paths-iii/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-17 17:05:49
// Runtime:    1 ms (beats 41.45%)
// Memory:     42.1 MB (beats 75.33%)
// Topics:     Array, Backtracking, Bit Manipulation, Matrix, Hamiltonian Path

class Solution {
    private static int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };
    public int uniquePathsIII(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        int startRow = 0;
        int startCol = 0;
        int remaining = 0;

        for(int r=0; r<n; r++){
            for(int c = 0; c<m; c++){
                if(grid[r][c] == 1 || grid[r][c] == 0){
                    remaining++;
                }

                if(grid[r][c] == 1){
                    startRow = r;
                    startCol = c;
                }
            }
        }

        boolean[][] visited = new boolean[n][m];

        return dfs(grid, visited, startRow, startCol, remaining);

    }

    private int dfs(int[][] grid, boolean[][] visited, int r, int c, int remaining){
        int n = grid.length;
        int m = grid[0].length;
        if(r < 0 || c < 0 || r >= n || c >= m || visited[r][c] || grid[r][c] == -1){
            return 0;
        }
        if(grid[r][c] == 2){
            if(remaining == 0){
                return 1;
            }else{
                return 0;
            }
        }
        visited[r][c] = true;
        int path = 0;
        for(int[] d : directions){
            path += dfs(grid, visited, r+d[0], c+d[1], remaining-1);
        }

        visited[r][c] = false;

        return path;
    }
}
