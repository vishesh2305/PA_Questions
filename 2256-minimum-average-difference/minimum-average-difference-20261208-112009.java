// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-08 11:20:09
// Runtime:    11 ms (beats 5.63%)
// Memory:     99.4 MB (beats 8.92%)
// Topics:     Array, Prefix Sum

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for(int i=1; i<n; i++){
            prefixSum[i] = nums[i] + prefixSum[i-1];
        }
        long [] suffix = new long [n];
        suffix[n-1] = nums[n-1];
        for(int i=n-2; i>=0; i--){
            suffix[i] = nums[i] + suffix[i+1];
        }

        Long minDiff = Long.MAX_VALUE;
        int ansIndex = 0;

        for(int i=0; i<n; i++){
            long leftavg = prefixSum[i]/(i+1);
            long rightavg;
            if(i != n-1){
            rightavg = suffix[i+1]/(n-(i+1));
            }else{
                rightavg = 0;
            }
            long diff = Math.abs(leftavg-rightavg);
            if(diff < minDiff){
                minDiff = diff;
                ansIndex = i;
            }
        }

        return ansIndex;


    }
}
