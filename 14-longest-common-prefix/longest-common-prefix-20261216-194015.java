// 14. Longest Common Prefix
// https://leetcode.com/problems/longest-common-prefix/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-16 19:40:15
// Runtime:    1 ms (beats 61.35%)
// Memory:     42.9 MB (beats 29.50%)
// Topics:     Array, String, Trie

class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];

        StringBuilder sb = new StringBuilder();

        for(int i=0; i<first.length(); i++){
            if(first.charAt(i) != last.charAt(i)) return sb.toString();

            sb.append(first.charAt(i));
        }

        return sb.toString();
    }
}
