// 34. Find First and Last Position of Element in Sorted Array
// https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 11:16:06
// Runtime:    0 ms (beats 100.00%)
// Memory:     47.6 MB (beats 67.49%)
// Topics:     Array, Binary Search

class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first = binarySearch(nums, 0, nums.length-1, target, true);
        int second = binarySearch(nums, 0, nums.length-1, target, false);

        return new int[]{first, second};
    }

    private int binarySearch(int[] nums, int low, int high, int target, boolean flag){
        int ans = -1;
        while(low <= high){
            int mid = low + (high - low)/2;

            if(nums[mid] == target){
                ans = mid;

                if(flag){
                    high = mid-1;
                }else{
                    low = mid+1;
                }
            }else if(nums[mid] < target){
                low = mid+1;
            }else{
                high = mid-1;
            }

        }
        return ans;
    }
}
