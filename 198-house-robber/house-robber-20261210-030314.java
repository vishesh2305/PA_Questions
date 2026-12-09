// 198. House Robber
// https://leetcode.com/problems/house-robber/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 03:03:14
// Runtime:    0 ms (beats 100.00%)
// Memory:     42.3 MB (beats 39.20%)
// Topics:     Array, Dynamic Programming

class Solution {
    public int rob(int[] nums) {
        int first = 0;
        int second = 0;

        for(int i : nums){
            int curr = Math.max(first + i, second);
            first = second;
            second = curr;
        }

        return second;
    }
}
