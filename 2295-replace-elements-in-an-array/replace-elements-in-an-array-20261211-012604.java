// 2295. Replace Elements in an Array
// https://leetcode.com/problems/replace-elements-in-an-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-11 01:26:04
// Runtime:    39 ms (beats 78.74%)
// Memory:     142.2 MB (beats 84.06%)
// Topics:     Array, Hash Table, Simulation

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<n; i++){
            map.put(nums[i], i);
        }

        for(int i=0; i<m; i++){
            int value = operations[i][0];
            int replacewith = operations[i][1];
            
            int index = map.get(value);
            nums[index] = replacewith;
            map.put(replacewith, index);
            map.remove(value);

        }

        return nums;

    }
}
