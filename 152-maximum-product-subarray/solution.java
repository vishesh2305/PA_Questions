// 152. Maximum Product Subarray
// https://leetcode.com/problems/maximum-product-subarray/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-11-29 14:48:08
// Runtime:    3 ms (beats 25.88%)
// Memory:     46.7 MB (beats 67.08%)
// Topics:     Array, Dynamic Programming

class Solution {
    public int maxProduct(int[] nums) {
        int MaxProd = nums[0];
        int MinProd = nums[0];

        int best = nums[0];

        for(int i=1; i<nums.length; i++){
            int prevMax = MaxProd;
            int prevMin = MinProd;

            MaxProd = Math.max(nums[i], Math.max(prevMax*nums[i], prevMin*nums[i]));

            MinProd = Math.min(nums[i], Math.min(prevMax*nums[i], prevMin*nums[i]));

            best = Math.max(best, Math.max(MaxProd, MinProd));
        }

        return best;
    }
}
