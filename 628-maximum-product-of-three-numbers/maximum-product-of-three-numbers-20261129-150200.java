// 628. Maximum Product of Three Numbers
// https://leetcode.com/problems/maximum-product-of-three-numbers/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-11-29 15:02:00
// Runtime:    3 ms (beats 88.18%)
// Memory:     46.6 MB (beats 97.12%)
// Topics:     Array, Math, Sorting

class Solution {
    public int maximumProduct(int[] nums) {
        int firstMax = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int thirdMax = Integer.MIN_VALUE;

        int firstMin = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;


        for(int i=0; i<nums.length; i++){
            if(nums[i] > firstMax){
                thirdMax = secondMax;
                secondMax = firstMax;
                firstMax = nums[i];
            }else if(nums[i] > secondMax){
                thirdMax = secondMax;
                secondMax = nums[i];
            }else if(nums[i] > thirdMax){
                thirdMax = nums[i];
            }
            
            if(nums[i] < firstMin && nums[i] <= secondMin){
                secondMin = firstMin;
                firstMin = nums[i];
            }else if(nums[i] < secondMin && nums[i] >= firstMin){
                secondMin = nums[i];
            }
        }

        return Math.max(firstMax*secondMax*thirdMax, firstMin*secondMin*firstMax);
    }
}
