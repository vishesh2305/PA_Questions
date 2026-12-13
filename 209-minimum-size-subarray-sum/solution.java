// 209. Minimum Size Subarray Sum
// https://leetcode.com/problems/minimum-size-subarray-sum/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 00:09:41
// Runtime:    1 ms (beats 99.87%)
// Memory:     68.8 MB (beats 45.86%)
// Topics:     Array, Binary Search, Sliding Window, Prefix Sum

class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        
        int minlen = Integer.MAX_VALUE;

        int left =0;

        int curr_sum = 0;


        for(int right = 0; right < n; right++){
            curr_sum += nums[right];
            while(curr_sum >= target){
                minlen = Math.min(minlen, right - left + 1);
                curr_sum -= nums[left];
                left++;
            }
        }

        if(minlen == Integer.MAX_VALUE) return 0;

        return minlen;

    }
}
