// 2256. Minimum Average Difference
// https://leetcode.com/problems/minimum-average-difference/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-08 11:32:28
// Runtime:    9 ms (beats 5.63%)
// Memory:     98.8 MB (beats 16.43%)
// Topics:     Array, Prefix Sum

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        long[] suffix = new long[n];

        prefix[0] = nums[0];
        suffix[n-1] = nums[n-1];

        for(int i=1; i<n; i++){
            prefix[i] = prefix[i-1] + nums[i];
        }

        for(int i=n-2; i>=0; i--){
            suffix[i] = nums[i] + suffix[i+1];
        }

        long minDiff = Long.MAX_VALUE;
        int index = 0;

        for(int i=0; i<n; i++){
            long leftavg = prefix[i]/(i+1);
            long rightavg;
            if(i==n-1){
                rightavg = 0;
            }else{
                rightavg = suffix[i+1]/(n-(i+1));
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
