// 442. Find All Duplicates in an Array
// https://leetcode.com/problems/find-all-duplicates-in-an-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 23:15:13
// Runtime:    6 ms (beats 94.78%)
// Memory:     57.1 MB (beats 80.77%)
// Topics:     Array, Hash Table, Sorting

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<nums.length; i++){
            int idx = Math.abs(nums[i]);
            if(nums[idx-1] < 0){
                result.add(idx);
            }
            nums[idx-1] *= -1;
        }

        return result;
    }
}
