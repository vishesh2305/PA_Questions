// 152. Maximum Product Subarray
// https://leetcode.com/problems/maximum-product-subarray/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-11-29 14:40:10
// Runtime:    3 ms (beats 25.88%)
// Memory:     46.7 MB (beats 67.08%)
// Topics:     Array, Dynamic Programming

class Solution {
    public int maxProduct(int[] nums) {
        int MaxProduct =  nums[0];

        int MinProduct = nums[0];

        int best = nums[0];

        for(int i=1; i<nums.length; i++){
            int prevMax = MaxProduct;
            int prevMin = MinProduct;


            MaxProduct = Math.max(prevMax * nums[i], Math.max(nums[i],prevMin*nums[i]));

            MinProduct = Math.min(prevMin * nums[i], Math.min(nums[i], prevMax * nums[i]));

            best = Math.max(best, Math.max(MaxProduct, MinProduct));
        }

        return best;
    }
}
