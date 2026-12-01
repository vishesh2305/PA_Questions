// 3. Longest Substring Without Repeating Characters
// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-01 12:00:21
// Runtime:    81 ms (beats 13.88%)
// Memory:     47.7 MB (beats 28.89%)
// Topics:     Hash Table, String, Sliding Window

class Solution {
    public int lengthOfLongestSubstring(String s) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();

        int MaxLen = 0;

        for(char c : s.toCharArray()){
            if(!set.contains(c)){
                set.add(c);
            }else{
                while(set.contains(c)){
                    set.removeFirst();
                }
                set.add(c);
            }

            MaxLen = Math.max(set.size(), MaxLen);
        }

        return MaxLen;
    }
}
