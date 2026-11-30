// 994. Rotting Oranges
// https://leetcode.com/problems/rotting-oranges/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-01 02:39:24
// Runtime:    2 ms (beats 95.25%)
// Memory:     43.9 MB (beats 41.20%)
// Topics:     Array, Breadth-First Search, Matrix

class Pair{
    int row;
    int col;

    Pair(int row, int col){
        this.row = row;
        this.col = col;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        int fcnt = 0;

        int[][] visited = new int[n][m];

        for(int i=0; i<n; i++){
            for(int j =0; j<m; j++){
                if(grid[i][j] == 2){
                    q.offer(new Pair(i, j));
                    visited[i][j] = 1;
                }else if(grid[i][j] == 1){
                    fcnt++;
                }
            }
        }

        if(fcnt == 0){
            return 0;
        }

        int minutes = 0;

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while(!q.isEmpty() && fcnt > 0){
            int waveSize = q.size();

            boolean rottedAnyThisMinute = false;


            for(int k = 0; k<waveSize; k++){
                Pair curr = q.poll();
                for(int dir = 0; dir < 4; dir++){
                    int nr = curr.row + dRow[dir];
                    int nc = curr.col + dCol[dir];

                    if(nr >=0 && nr < n && nc >=0 && nc <m && visited[nr][nc] == 0 && grid[nr][nc] == 1){
                        visited[nr][nc] = 1;
                        grid[nr][nc] = 2;
                        fcnt--;
                        q.offer(new Pair(nr, nc));
                        rottedAnyThisMinute = true;
                    }
                }
            }

            if(rottedAnyThisMinute){
                minutes++;
            }

        }

        return fcnt == 0 ? minutes : -1;

    }
}
