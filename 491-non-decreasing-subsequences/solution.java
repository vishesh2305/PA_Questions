// 491. Non-decreasing Subsequences
// https://leetcode.com/problems/non-decreasing-subsequences/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-17 18:27:15
// Runtime:    8 ms (beats 59.20%)
// Memory:     52.2 MB (beats 73.98%)
// Topics:     Array, Hash Table, Backtracking, Bit Manipulation

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> findSubsequences(int[] nums) {
        backtrack(nums, 0, new ArrayList<>());

        return result;
    }
    private void backtrack(int[] nums, int start, List<Integer> ds){
        if(ds.size() >= 2){
            result.add(new ArrayList<>(ds));
        }

        if(start > nums.length) return;

        Set<Integer> seen = new HashSet<>();

        for(int i= start; i<nums.length; i++){

            if(seen.contains(nums[i])) continue;
            if(ds.isEmpty() || nums[i] >= ds.get(ds.size()-1)){
                seen.add(nums[i]);
                ds.add(nums[i]);
                backtrack(nums, i+1, ds);
                ds.remove(ds.size()-1);
            }
        }
    }
}
