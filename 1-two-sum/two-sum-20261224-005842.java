// 1. Two Sum
// https://leetcode.com/problems/two-sum/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-24 00:58:42
// Runtime:    6 ms (beats 46.42%)
// Memory:     46.1 MB (beats 94.49%)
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
