// 3884. First Matching Character From Both Ends
// https://leetcode.com/problems/first-matching-character-from-both-ends/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-04 21:06:32
// Runtime:    1 ms (beats 81.30%)
// Memory:     42.5 MB (beats 92.77%)
// Topics:     Two Pointers, String

class Solution {
    public int firstMatchingIndex(String s) {
        char [] array = s.toCharArray();

        int n = array.length;


        int minIndex = Integer.MAX_VALUE;

        for(int i=0; i<n; i++){
            if(array[i] == array[n-i-1]){
                minIndex = Math.min(minIndex, i);
            }
        }

        if(minIndex == Integer.MAX_VALUE){
            return -1;
        }

        return minIndex;

    }
}
