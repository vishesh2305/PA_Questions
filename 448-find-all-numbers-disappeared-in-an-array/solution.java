// 448. Find All Numbers Disappeared in an Array
// https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-12 23:30:27
// Runtime:    6 ms (beats 83.02%)
// Memory:     66.5 MB (beats 80.78%)
// Topics:     Array, Hash Table

class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<n; i++){
            int idx = Math.abs(nums[i])-1;
            if(nums[idx] > 0){
                nums[idx] *= -1;
            }
        }

        for(int i=0; i<n; i++){
            if(nums[i] > 0){
                result.add(i+1);
            }
        }


        return result;

    }
}
