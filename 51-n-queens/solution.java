// 51. N-Queens
// https://leetcode.com/problems/n-queens/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-16 12:41:55
// Runtime:    2 ms (beats 81.32%)
// Memory:     46.5 MB (beats 8.69%)
// Topics:     Array, Backtracking, Algorithm X

class Solution {
    List<List<String>> result = new ArrayList<>();
    public List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for(char[] row : board){
            Arrays.fill(row, '.');
        }

        helper(board,n, 0);

        return result;

    }
    private void helper(char[][] board, int N, int row){
        if(row == N){
            List<String> sub = new ArrayList<>();
            for(int i=0; i<N; i++){
                sub.add(new String(board[i]));
            }
            result.add(sub);
            return;
        }

        for(int i=0; i<N; i++){
            if(isSafe(board, row, i, N)){
                board[row][i] = 'Q';
                helper(board, N, row+1);
                board[row][i] = '.';
            }
        }

    }

    private boolean isSafe(char[][]board,int row, int col, int N){
        for(int i=0; i<row; i++){
            if(board[i][col] == 'Q'){
                return false;
            }
        }

        int i=row-1;
        int j=col-1;
        
        while(i >= 0 && j >= 0){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j--;
        }

        i=row-1;
        j=col+1;
        while(i >= 0 && j < N){
            if(board[i][j] == 'Q'){
                return false;
            }
            i--;
            j++;
        }

        return true;
    }
}
