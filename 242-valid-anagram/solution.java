// 242. Valid Anagram
// https://leetcode.com/problems/valid-anagram/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-11-29 16:43:48
// Runtime:    15 ms (beats 27.79%)
// Memory:     46.3 MB (beats 18.26%)
// Topics:     Hash Table, String, Sorting

class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;


        Map<Character, Integer> map = new HashMap<>();

        for(char c : s.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        };

        for(char a : t.toCharArray()){
            if(map.containsKey(a)){
                map.put(a, map.get(a)-1);
                if(map.get(a) == 0){
                    map.remove(a);
                }
            }else{
                return false;
            }
        }

        return true;

    }
}
