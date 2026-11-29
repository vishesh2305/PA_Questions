// 242. Valid Anagram
// https://leetcode.com/problems/valid-anagram/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-11-29 16:49:46
// Runtime:    2 ms (beats 99.66%)
// Memory:     44 MB (beats 76.65%)
// Topics:     Hash Table, String, Sorting

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        int n = s.length();

        int[] freq = new int[26];

        for(char c : s.toCharArray()){
            freq[c-'a']++;
        }

        for(char a : t.toCharArray()){
            freq[a-'a']--;
            if(freq[a-'a'] < 0) return false;
        }

        return true;
    }
}
