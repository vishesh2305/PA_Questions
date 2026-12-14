// 78. Subsets
// https://leetcode.com/problems/subsets/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-15 01:37:26
// Runtime:    1 ms (beats 98.90%)
// Memory:     43.6 MB (beats 69.68%)
// Topics:     Array, Backtracking, Bit Manipulation

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        helper(nums, new ArrayList<>(), 0);

        return result;
    }
    private void helper(int[] nums, List<Integer> ds, int index){
        if(index == nums.length){
            result.add(new ArrayList<>(ds));
            return;
        }

        ds.add(nums[index]);
        helper(nums, ds, index+1);
        ds.remove(ds.size()-1);
        helper(nums, ds, index+1);

    }
}
