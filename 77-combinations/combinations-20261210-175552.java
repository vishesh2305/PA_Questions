// 77. Combinations
// https://leetcode.com/problems/combinations/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 17:55:52
// Runtime:    16 ms (beats 84.22%)
// Memory:     97.5 MB (beats 67.28%)
// Topics:     Backtracking

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        int[] numbers = new int[n];

        for(int i=1; i<=n; i++){
            numbers[i-1] = i;
        }

        helper( k, 0, numbers, new ArrayList<>());

        return result;
    }

    private void helper(int k, int index, int[] numbers, List<Integer> res){
        if(res.size() == k){
            result.add(new ArrayList<>(res));
            return;
        }

        if(index == numbers.length){
            return;
        }

        for(int i=index; i < numbers.length; i++){
            res.add(numbers[i]);
            helper( k , i+1, numbers, res);
            res.remove(res.size() - 1);
        }


    }
}
