// 1456. Maximum Number of Vowels in a Substring of Given Length
// https://leetcode.com/problems/maximum-number-of-vowels-in-a-substring-of-given-length/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 20:02:48
// Runtime:    12 ms (beats 84.85%)
// Memory:     45.9 MB (beats 49.35%)
// Topics:     String, Sliding Window

class Solution {
    public int maxVowels(String s, int k) {
        int maxvowel = 0;

        int currcount = 0;

        for(int i=0; i<k; i++){

            if(checkvowel(s.charAt(i))){
                currcount++;
            }
        }
        maxvowel = Math.max(currcount, maxvowel);

        for(int j=k; j<s.length(); j++){
            if(checkvowel(s.charAt(j))){
                currcount++;
            }

            if(checkvowel(s.charAt(j-k))){
                currcount--;
            }
            maxvowel = Math.max(currcount, maxvowel);
        }

        return maxvowel;

    }

    private boolean checkvowel(char c){
        if(c=='a' || c=='e' || c=='i' || c=='o' || c=='u'){
            return true;
        }
        return false;
    }
}
