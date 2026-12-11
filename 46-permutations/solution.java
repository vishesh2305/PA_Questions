// 46. Permutations
// https://leetcode.com/problems/permutations/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-11 21:48:55
// Runtime:    1 ms (beats 89.46%)
// Memory:     44.9 MB (beats 63.15%)
// Topics:     Array, Backtracking

class Solution {
    List<List<Integer>> result = new ArrayList<>();
    public List<List<Integer>> permute(int[] nums) {
        int n = nums.length;

        boolean[] used = new boolean[n];

        helper(nums, used, new ArrayList<>());

        return result;

    }

    private void helper(int[] nums, boolean[] used, List<Integer> ds){
        if(ds.size() == nums.length){
            result.add(new ArrayList<>(ds));
            return;
        }

        for(int i=0; i<nums.length; i++){
            if(used[i]) continue;
            ds.add(nums[i]);
            used[i] = true;
            helper(nums, used, ds);
            used[i] = false;
            ds.remove(ds.size() - 1);
        }

    }
}
