// 3884. First Matching Character From Both Ends
// https://leetcode.com/problems/first-matching-character-from-both-ends/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-04 21:11:01
// Runtime:    1 ms (beats 81.30%)
// Memory:     42.7 MB (beats 86.41%)
// Topics:     Two Pointers, String

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i=0; i<n; i++){
            if(s.charAt(i) == s.charAt(n-i-1)){
                return i;
            }
        }
        return -1;
    }
}
