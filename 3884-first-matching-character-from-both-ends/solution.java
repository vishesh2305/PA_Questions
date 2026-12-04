// 3884. First Matching Character From Both Ends
// https://leetcode.com/problems/first-matching-character-from-both-ends/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-04 21:09:59
// Runtime:    1 ms (beats 81.30%)
// Memory:     43.4 MB (beats 13.47%)
// Topics:     Two Pointers, String

class Solution {
    public int firstMatchingIndex(String s) {
        char [] array = s.toCharArray();
        int n = array.length;
        for(int i=0; i<n; i++){
            if(array[i] == array[n-i-1]){
                return i;
            }
        }
        return -1;
    }
}
