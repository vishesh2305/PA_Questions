// 1844. Replace All Digits with Characters
// https://leetcode.com/problems/replace-all-digits-with-characters/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-13 20:51:52
// Runtime:    0 ms (beats 100.00%)
// Memory:     42.3 MB (beats 78.92%)
// Topics:     String

class Solution {
    public String replaceDigits(String s) {
        
        char[] ch = s.toCharArray();

        for(int i=1; i<s.length(); i++){
            if(i % 2 != 0){
                char temp = (char)(ch[i-1]+(ch[i]-'0'));
                ch[i] = temp;
            }
        }


        return new String(ch);

    }
}
