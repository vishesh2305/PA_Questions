// 1. Two Sum
// https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-19 16:44:44
// Runtime:    6 ms (beats 46.24%)
// Memory:     45.8 MB (beats 97.79%)
// Topics:     Array, Hash Table

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int[] res = new int[2];

        for(int i=0; i<nums.length; i++){
            int comp = target - nums[i];

            if(map.containsKey(comp)){
                res[0] = i;
                res[1] = map.get(comp);
            }
            map.put(nums[i],i);
        }

        return res;
    }
}
