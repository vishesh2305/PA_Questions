// 387. First Unique Character in a String
// https://leetcode.com/problems/first-unique-character-in-a-string/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-16 19:09:13
// Runtime:    5 ms (beats 99.36%)
// Memory:     46.8 MB (beats 8.00%)
// Topics:     Hash Table, String, Queue, Counting

class Solution {
    public int firstUniqChar(String s) {
        int n = s.length();

        int[] freq = new int[26];

        for(int i=0; i<n; i++){
            freq[s.charAt(i) - 'a']++;
        }

        for(int i=0; i<n; i++){
            if(freq[s.charAt(i) - 'a'] == 1){
                return i;
            }
        }

        return -1;
    }
}
