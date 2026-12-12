// 54. Spiral Matrix
// https://leetcode.com/problems/spiral-matrix/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 20:50:22
// Runtime:    0 ms (beats 100.00%)
// Memory:     42.5 MB (beats 61.30%)
// Topics:     Array, Matrix, Simulation

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> result = new ArrayList<>();

        int n = matrix.length;
        int m = matrix[0].length;

        int left = 0;
        int right = m-1;
        int top = 0;
        int bottom = n-1;

        while(left <= right && top <= bottom){

            for(int i=left; i<= right; i++){
                result.add(matrix[top][i]);
            }
            top++;

            for(int i=top; i<= bottom; i++){
                result.add(matrix[i][right]);
            }
            right--;

            if(top <= bottom){
                for(int i=right; i>= left; i--){
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }

            if(left <= right){
                for(int i=bottom; i>=top; i--){
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }

        return result;

    }
}
