// 51. N-Queens
// https://leetcode.com/problems/n-queens/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-12 00:40:56
// Runtime:    2 ms (beats 80.66%)
// Memory:     45.5 MB (beats 98.00%)
// Topics:     Array, Backtracking, Algorithm X

class Solution {
    List<List<String>> result = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for(char[] row : board){
            Arrays.fill(row, '.');
        }

        helper(n, board, 0);

        return result;

    }
    private void helper(int n, char[][] board, int row){
        if(row==n){
            List<String> res = new ArrayList<>();

            for(int i=0; i<n; i++){
                res.add(new String(board[i]));
            }
            result.add(res);
            return;
        }

        for(int i = 0; i < n; i++){
            if(isSafe(board, row, i, n)){
                board[row][i] = 'Q';
                helper(n, board, row+1);
                board[row][i] = '.';
            }
        }

    }

    private boolean isSafe(char[][] board, int row, int col, int N){
        for(int i=0; i<row; i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        int i=row-1;
        int j=col-1;

        while(i>=0 && j>=0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j--;
        }

        i=row-1;
        j=col+1;
        while(i >=0 && j < N){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }

        return true;
    }
}
