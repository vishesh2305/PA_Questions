// 977. Squares of a Sorted Array
// https://leetcode.com/problems/squares-of-a-sorted-array/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 18:55:56
// Runtime:    1 ms (beats 100.00%)
// Memory:     47 MB (beats 41.46%)
// Topics:     Array, Two Pointers, Sorting

class Solution {
    public int[] sortedSquares(int[] nums) {
        int left = 0;
        int right = nums.length-1;
        int i = nums.length-1;

        int[] result = new int[i+1];


        while(left <= right){
            int ans1 = nums[left] * nums[left];
            int ans2 = nums[right] * nums[right];

            if(ans1 > ans2){
                result[i--] = ans1;
                left++;
            }else{
                result[i--] = ans2;
                right--;
            }
        }

        return result; 
    }
}
