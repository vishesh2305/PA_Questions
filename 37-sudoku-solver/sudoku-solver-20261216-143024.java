// 37. Sudoku Solver
// https://leetcode.com/problems/sudoku-solver/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-16 14:30:24
// Runtime:    390 ms (beats 41.94%)
// Memory:     42.4 MB (beats 55.56%)
// Topics:     Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links

class Solution {
    public void solveSudoku(char[][] board) {
        solve(board);
    }
    private boolean solve(char[][] board){
        int n = board.length;
        int m = board[0].length;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(board[i][j] == '.'){

                    for(char c = '1'; c <= '9'; c++){
                        if(isValid(board, i, j, c)){
                            board[i][j] = c;
                            if(solve(board)){
                                return true;
                            }else{
                                board[i][j] = '.';
                            }
                        }
                    }
                    return false;

                }
            }
        }

        return true;
    }

    private boolean isValid(char[][] board, int row, int col, char c){
        for(int i=0; i<9; i++){
            if(board[row][i] == c){
                return false;
            }
            if(board[i][col] == c){
                return false;
            }

            if(board[3 * (row / 3) + (i / 3)][3 * (col/3) + (i%3)] == c){
                return false;
            }
        }
        return true;
    }
}
