// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-08 11:37:38
// Runtime:    6 ms (beats 43.66%)
// Memory:     92.1 MB (beats 76.06%)
// Topics:     Array, Prefix Sum

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        long totalsum = 0;

        for(int i : nums){
            totalsum += i;
        }

        long leftSum = 0;
        long minDiff = Long.MAX_VALUE;
        int index = 0;

        for(int i=0; i<n; i++){
            leftSum += nums[i];
            long leftavg = leftSum/(i+1);
            long rightavg;
            if(i==n-1){
                rightavg = 0;
            }else{
                rightavg = (totalsum - leftSum)/(n-(i+1));
            }

            long Diff = Math.abs(leftavg- rightavg);
            if(Diff < minDiff){
                minDiff = Diff;
                index = i;
            }
        }

        return index;

    }
}
