// 11. Container With Most Water
// https://leetcode.com/problems/container-with-most-water/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-11-29 15:08:50
// Runtime:    5 ms (beats 83.80%)
// Memory:     77 MB (beats 41.45%)
// Topics:     Array, Two Pointers, Greedy

class Solution {
    public int maxArea(int[] height) {
        int MaxVol = Integer.MIN_VALUE;

        int left = 0;
        int right = height.length-1;

        while(left < right){
            int currvol = Math.min(height[left], height[right])*(right-left);
            MaxVol = Math.max(MaxVol, currvol);

            if(height[left] < height[right]){
                left++;
            }else{
                right--;
            }
        }

        return MaxVol;
    }
}
