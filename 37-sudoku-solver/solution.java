// 37. Sudoku Solver
// https://leetcode.com/problems/sudoku-solver/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-16 14:24:13
// Runtime:    404 ms (beats 12.72%)
// Memory:     42.5 MB (beats 37.75%)
// Topics:     Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links

class Solution {
    public void solveSudoku(char[][] board) {
        helper(board);
    }

    private boolean helper(char[][] board){
        int n = board.length;
        int m = board[0].length;

        for(int i=0; i<n; i++){
            for(int j=0; j<m; j++){
                if(board[i][j] == '.'){

                    for(char c='1'; c<= '9'; c++){
                        if(isValid(board, i, j, c)){
                            board[i][j] = c;

                            if(helper(board) == true){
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
            if(board[i][col] == c){
                return false;
            }
            if(board[row][i] == c){
                return false;
            }

            if(board[3 * (row / 3) + (i/3)][3* (col / 3)+ (i % 3)] == c){
                return false;
            }
        }

        return true;
    }
}
