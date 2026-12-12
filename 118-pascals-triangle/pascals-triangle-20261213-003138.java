// 118. Pascal's Triangle
// https://leetcode.com/problems/pascals-triangle/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-13 00:31:38
// Runtime:    1 ms (beats 97.82%)
// Memory:     42.9 MB (beats 52.19%)
// Topics:     Array, Dynamic Programming

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> result = new ArrayList<>();
        
        for(int i=0; i<numRows; i++){
            List<Integer> curr = new ArrayList<>();
            for(int j=0; j<=i; j++){
                if(j==0 || j==i){
                    curr.add(1);
                }else{
                    curr.add(result.get(i-1).get(j-1) + result.get(i-1).get(j));
                }
            }
            result.add(curr);
        }
        return result;
    }
}
