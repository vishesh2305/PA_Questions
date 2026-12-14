// 33. Search in Rotated Sorted Array
// https://leetcode.com/problems/search-in-rotated-sorted-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 12:14:26
// Runtime:    0 ms (beats 100.00%)
// Memory:     43.2 MB (beats 76.88%)
// Topics:     Array, Binary Search

class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length-1;


        while(low <= high){
            int mid = low + (high - low)/2;

            if(nums[mid] == target){
                return mid;
            }

            if(nums[low] <= nums[mid]){
                if(nums[low] <= target && nums[mid] > target){
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }else{
                if(nums[high] >= target && nums[mid] < target){
                    low = mid+1;
                }else{
                    high = mid-1;
                }
            }

        }

        return -1;

    }
}
