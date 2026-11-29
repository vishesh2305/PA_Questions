// 42. Trapping Rain Water
// https://leetcode.com/problems/trapping-rain-water/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-11-29 16:28:02
// Runtime:    1 ms (beats 85.00%)
// Memory:     47.8 MB (beats 33.41%)
// Topics:     Array, Two Pointers, Dynamic Programming, Stack, Monotonic Stack

class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] prefix = new int[n];

        prefix[0] = height[0];

        for(int i=1; i<n; i++){
            prefix[i] = Math.max(height[i], prefix[i-1]);
        }

        int total = 0;

        int[] suffix = new int[n];
        suffix[n-1] = height[n-1];
        for(int i=n-2; i>=0; i--){
            suffix[i] = Math.max(height[i], suffix[i+1]);
        }

        for(int i=0; i<n; i++){
            
            if(height[i] < prefix[i] && height[i] < suffix[i]){
                total += Math.min(prefix[i], suffix[i]) - height[i];
            }
        }

        return total;
    }
}
