// 509. Fibonacci Number
// https://leetcode.com/problems/fibonacci-number/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-10 00:37:52
// Runtime:    7 ms (beats 42.64%)
// Memory:     41.3 MB (beats 92.78%)
// Topics:     Math, Dynamic Programming, Recursion, Memoization

class Solution {
    public int fib(int n) {
        if(n==0) return 0;
        if(n <= 2) return 1;

        return fib(n-1)+fib(n-2);
        
    }
}
