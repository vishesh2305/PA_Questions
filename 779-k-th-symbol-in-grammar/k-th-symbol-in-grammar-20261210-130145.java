// 779. K-th Symbol in Grammar
// https://leetcode.com/problems/k-th-symbol-in-grammar/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 13:01:45
// Runtime:    0 ms (beats 100.00%)
// Memory:     41.7 MB (beats 21.52%)
// Topics:     Math, Bit Manipulation, Recursion

class Solution {
    public int kthGrammar(int n, int k) {

        if(n==1) return 0;

        int mid = (int) Math.pow(2, n-2);

        if(k <= mid){
            return kthGrammar(n-1, k);
        }

        return (1 - kthGrammar(n-1,k-mid));


    }
}
