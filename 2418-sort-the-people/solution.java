// 2418. Sort the People
// https://leetcode.com/problems/sort-the-people/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 21:02:00
// Runtime:    20 ms (beats 26.00%)
// Memory:     46.6 MB (beats 76.40%)
// Topics:     Array, Hash Table, String, Sorting

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;

        String[] result = new String[n];

        for(int i=0; i<n; i++){

            int currMax = Integer.MIN_VALUE;
            int index = -1;
            for(int j=0; j<n; j++){
                if(heights[j] > currMax){
                    currMax = heights[j];
                    index = j;
                }
            }
            result[i] = names[index];
            heights[index] = -1;
        }

        return result;


    }

    
}
