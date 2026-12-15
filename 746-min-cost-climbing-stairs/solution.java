// 746. Min Cost Climbing Stairs
// https://leetcode.com/problems/min-cost-climbing-stairs/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-15 13:35:36
// Runtime:    1 ms (beats 90.94%)
// Memory:     44.6 MB (beats 10.41%)
// Topics:     Array, Dynamic Programming

class Solution {
    public int minCostClimbingStairs(int[] cost) {
        Integer[] memo = new Integer[cost.length];
        return Math.min(mincost(cost,memo, 0), mincost(cost,memo, 1));
    }

    private int mincost(int[] cost,Integer[] memo, int index){
        if(index >= cost.length) return 0;

        if(memo[index] != null){
            return memo[index];
        }

        memo[index] = cost[index] + Math.min(mincost(cost,memo, index+1), mincost(cost,memo, index+2));

        return memo[index];
    }
}
