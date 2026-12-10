// 77. Combinations
// https://leetcode.com/problems/combinations/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 17:59:24
// Runtime:    19 ms (beats 60.92%)
// Memory:     97.5 MB (beats 67.28%)
// Topics:     Backtracking

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> combine(int n, int k) {
        int[] numbers = new int[n];
        for(int i=1; i<=n; i++){
            numbers[i-1] = i;
        }

        helper(numbers, k, 0, new ArrayList<>());

        return result;
    }

    private void helper(int[] numbers, int k, int index, List<Integer> res){
        if(res.size() == k){
            result.add(new ArrayList<>(res));
            return;
        }

        for(int i=index; i<numbers.length; i++){
            res.add(numbers[i]);
            helper(numbers, k, i+1, res);
            res.remove(res.size() - 1);
        }

    }
}
