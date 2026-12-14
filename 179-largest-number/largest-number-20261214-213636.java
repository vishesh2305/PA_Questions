// 179. Largest Number
// https://leetcode.com/problems/largest-number/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 21:36:36
// Runtime:    7 ms (beats 73.90%)
// Memory:     44.8 MB (beats 13.98%)
// Topics:     Array, String, Greedy, Sorting

class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;

        String[] strnums = new String[n];

        for(int i=0; i<n; i++){
            strnums[i] = String.valueOf(nums[i]);
        }

        Arrays.sort(strnums, (a, b) -> (b+a).compareTo(a+b));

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
