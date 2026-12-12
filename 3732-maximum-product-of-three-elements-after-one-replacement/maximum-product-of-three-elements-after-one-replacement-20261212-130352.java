// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 13:03:52
// Runtime:    43 ms (beats 53.64%)
// Memory:     96.6 MB (beats 69.09%)
// Topics:     Array, Math, Greedy, Sorting

class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long maxVal = 100_000L;

        

        long besttwo = Math.max(Math.abs(((long) nums[0]*nums[1])), Math.max(Math.abs(((long) nums[n-1]*nums[n-2])), Math.abs((long) nums[0] * nums[n-1])));

        return maxVal * besttwo;

    }
}
