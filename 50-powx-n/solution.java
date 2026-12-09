// 50. Pow(x, n)
// https://leetcode.com/problems/powx-n/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 01:15:21
// Runtime:    1 ms (beats 90.43%)
// Memory:     47.3 MB (beats 66.37%)
// Topics:     Math, Recursion

class Solution {
    public double myPow(double x, int n) {
        long power = n;

        double ans = helper(x, power);

        if(n < 0){
            return 1.0/ans;
        }else{
            return ans;
        }

    }

    private double helper( double x, long pow){
        if(pow == 0) return 1;

        double h = helper(x, pow/2);

        if(pow % 2 == 0) return h*h;
        return x*h*h;
    }
}
