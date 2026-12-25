// 1. Two Sum
// https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-26 00:30:09
// Runtime:    6 ms (beats 46.43%)
// Memory:     45.7 MB (beats 98.85%)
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
