// 50. Pow(x, n)
// https://leetcode.com/problems/powx-n/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-15 12:27:36
// Runtime:    1 ms (beats 97.13%)
// Memory:     47.7 MB (beats 31.73%)
// Topics:     Math, Recursion

class Solution {
    public double myPow(double x, int n) {
        long pow = n;

        double ans = helper(x, n);

        if(n < 0){
            return 1.0/ans;
        }else{
            return ans;
        }
    }

    private double helper(double x, int n){
        if(n == 0) return 1;

        double h = helper(x, n/2);

        if(n % 2 == 0) return h*h;

        return x*h*h;
    }
}
