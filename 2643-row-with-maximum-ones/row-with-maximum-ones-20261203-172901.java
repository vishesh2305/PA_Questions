// 2643. Row With Maximum Ones
// https://leetcode.com/problems/row-with-maximum-ones/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-03 17:29:01
// Runtime:    6 ms (beats 16.27%)
// Memory:     48.1 MB (beats 32.36%)
// Topics:     Array, Matrix

class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int bestcount = 0;
        int  bestrow = 0;
        int n = mat.length;
        int m = mat[0].length;
        for(int i=0; i<n; i++){
            int currmax = 0;
            for(int j=0; j<m; j++){
                if(mat[i][j] == 1){
                    currmax++;
                }
            }
            if(currmax > bestcount){
                bestcount = currmax;
                bestrow = i;
            }
        }


        return new int[] {bestrow, bestcount};

    }
}
