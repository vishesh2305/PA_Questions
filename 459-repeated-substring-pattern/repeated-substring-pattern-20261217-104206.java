// 459. Repeated Substring Pattern
// https://leetcode.com/problems/repeated-substring-pattern/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-17 10:42:06
// Runtime:    78 ms (beats 19.91%)
// Memory:     46.5 MB (beats 18.63%)
// Topics:     String, String Matching, Z Algorithm, Knuth–Morris–Pratt Algorithm

class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String newString = s+s;
        newString = newString.substring(1, newString.length() - 1);

        return newString.contains(s);
    }
}
