// 344. Reverse String
// https://leetcode.com/problems/reverse-string/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-10 01:19:12
// Runtime:    2 ms (beats 10.81%)
// Memory:     48.7 MB (beats 8.45%)
// Topics:     Two Pointers, String

class Solution {

    private void helper(char[] s, int left, int right){
        if(left >= right) return;

        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;

        helper(s, left+1, right-1);
    }
    public void reverseString(char[] s) {
        helper(s, 0, s.length - 1);
    }
}
