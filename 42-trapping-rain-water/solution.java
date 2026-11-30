// 42. Trapping Rain Water
// https://leetcode.com/problems/trapping-rain-water/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-01 01:38:07
// Runtime:    1 ms (beats 87.19%)
// Memory:     48.4 MB (beats 15.35%)
// Topics:     Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack

class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] prefix = new int[n];
        prefix[0] = height[0];

        for(int i=1; i<n; i++){
            prefix[i] = Math.max(prefix[i-1], height[i]);
        }

        int[] suffix = new int[n];
        suffix[n-1] = height[n-1];

        for(int i=n-2; i>=0; i--){
            suffix[i] = Math.max(suffix[i+1], height[i]);
        }

        

        int left = 0;
        int right = n-1;

        int total = 0;

        for(int i=0; i<n; i++){
            total += Math.min(prefix[i], suffix[i]) - height[i];
        }

        return total;

    }
}
