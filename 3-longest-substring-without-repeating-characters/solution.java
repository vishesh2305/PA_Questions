// 3. Longest Substring Without Repeating Characters
// https://leetcode.com/problems/longest-substring-without-repeating-characters/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-29 23:33:25
// Runtime:    80 ms (beats 15.03%)
// Memory:     47.6 MB (beats 15.57%)
// Topics:     Hash Table, String, Sliding Window

class Solution {
    public int lengthOfLongestSubstring(String s) {
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        int maxlen = 0;

        for(char c : s.toCharArray()){
            if(!set.contains(c)){
                set.add(c);
            }else{
                while(set.contains(c)){
                    set.removeFirst();
                }
                set.add(c);
            }
            maxlen = Math.max(maxlen, set.size());
        }

        return maxlen;
    }
}
