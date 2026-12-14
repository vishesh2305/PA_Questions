// 704. Binary Search
// https://leetcode.com/problems/binary-search/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 11:02:22
// Runtime:    0 ms (beats 100.00%)
// Memory:     48.1 MB (beats 5.57%)
// Topics:     Array, Binary Search

class Solution {
    public int search(int[] nums, int target) {
        int low = 0;
        int high = nums.length - 1;


        while(low <= high){
            int mid = low + (high - low)/2;

            if(nums[mid] == target){
                return mid;
            }

            if(nums[mid] < target){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }

        return -1;
    }
}
