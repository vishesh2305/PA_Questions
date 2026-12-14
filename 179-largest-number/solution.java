// 179. Largest Number
// https://leetcode.com/problems/largest-number/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 21:33:53
// Runtime:    6 ms (beats 97.42%)
// Memory:     44.7 MB (beats 19.35%)
// Topics:     Array, String, Greedy, Sorting

class Solution {
    public String largestNumber(int[] nums) {

        String[] strnums = new String[nums.length];

        for(int i=0; i<nums.length; i++){
            strnums[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(strnums, (a , b) -> (b + a).compareTo(a + b));

        if(strnums[0].equals("0")){
            return "0";
        }

        StringBuilder sb = new StringBuilder();

        for(String s : strnums){
            sb.append(s);
        }

        return sb.toString();
        
    }
}
