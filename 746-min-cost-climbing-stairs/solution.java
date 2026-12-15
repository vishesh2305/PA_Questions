// 746. Min Cost Climbing Stairs
// https://leetcode.com/problems/min-cost-climbing-stairs/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-15 13:40:07
// Runtime:    1 ms (beats 90.94%)
// Memory:     44.2 MB (beats 82.36%)
// Topics:     Array, Dynamic Programming

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;

        int[] memo = new int[n];

        Arrays.fill(memo, -1);

        return Math.min(helper(cost, memo, 0), helper(cost, memo, 1));

    }

    private int helper(int[] cost, int[] memo, int index){
        if(index >= cost.length) return 0;


        if(memo[index] != -1){
            return memo[index];
        }

        memo[index] = cost[index] + Math.min(helper(cost, memo, index+1) , helper(cost, memo, index+2));

        return memo[index];

    }
}
