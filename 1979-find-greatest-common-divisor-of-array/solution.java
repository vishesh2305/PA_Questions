// 1979. Find Greatest Common Divisor of Array
// https://leetcode.com/problems/find-greatest-common-divisor-of-array/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-10 00:05:13
// Runtime:    0 ms (beats 100.00%)
// Memory:     44 MB (beats 97.95%)
// Topics:     Array, Math, Number Theory, Euclidean Algorithm, Greatest Common Divisor

class Solution {
    public int findGCD(int[] nums) {
        int smallest = Integer.MAX_VALUE;
        int largest = Integer.MIN_VALUE;

        for(int i : nums){
            smallest = Math.min(smallest, i);
            largest = Math.max(largest, i);
        }

        return GCD(largest, smallest);

    }

    public int GCD(int i, int j){
        if(j==0) return i;

        return GCD(j, i%j);
    }
}
