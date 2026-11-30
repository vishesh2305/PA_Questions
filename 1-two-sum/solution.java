// 1. Two Sum
// https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-11-30 23:55:13
// Runtime:    6 ms (beats 46.11%)
// Memory:     45.8 MB (beats 98.58%)
// Topics:     Array, Hash Table

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int[] res = new int[2];

        for(int i=0; i<nums.length; i++){
            int comp = target - nums[i];
            if(map.containsKey(comp)){
                res[0] = map.get(comp);
                res[1] = i;
            }
            map.put(nums[i], i);
        }

        return res;
    }
}
