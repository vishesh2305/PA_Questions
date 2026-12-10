// 17. Letter Combinations of a Phone Number
// https://leetcode.com/problems/letter-combinations-of-a-phone-number/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-10 17:07:11
// Runtime:    0 ms (beats 100.00%)
// Memory:     42.6 MB (beats 93.28%)
// Topics:     Hash Table, String, Backtracking

class Solution {
    List<String> result = new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        String[] phChars = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

        helper(digits, phChars, 0, new StringBuilder());

        return result;
    }

    private void helper(String digits, String[] phChars, int index, StringBuilder sb){
        if(index == digits.length()){
            result.add(sb.toString());
            return;
        }

        int digit = digits.charAt(index) - '0';

        for(char ch : phChars[digit].toCharArray()){
            sb.append(ch);
            helper(digits, phChars, index+1, sb);
            sb.deleteCharAt(sb.length() - 1);
        }

    }
}
