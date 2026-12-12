// 3732. Maximum Product of Three Elements After One Replacement
// https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 13:22:20
// Runtime:    3 ms (beats 100.00%)
// Memory:     97 MB (beats 14.55%)
// Topics:     Array, Math, Greedy, Sorting

class Solution {
    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;
        

        for(int i : nums){
            
            if(i > max1){
                max2 = max1;
                max1 = i;
            }else if(i > max2){
                max2 = i;
            }

            if( i < min1){
                min2 = min1;
                min1 = i;
            }else if(i < min2){
                min2 = i;
            }
        }

        long maxval = Math.max( Math.abs((long)max1*max2), Math.max(Math.abs((long)min1*min2), Math.abs((long)min1*max1)) );

        long max = 100_000L;

        return max*maxval;

    }
}
