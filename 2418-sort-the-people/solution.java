// 2418. Sort the People
// https://leetcode.com/problems/sort-the-people/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 21:12:04
// Runtime:    9 ms (beats 88.35%)
// Memory:     46.5 MB (beats 86.38%)
// Topics:     Array, Hash Table, String, Sorting

class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        int n = names.length;

        int[][] pair = new int[n][2];

        for(int i=0; i<n; i++){
            pair[i][0] = heights[i];
            pair[i][1] = i;
        }

        Arrays.sort(pair, (a, b) -> Integer.compare(b[0], a[0]));
        String[] result = new String[n];
        for(int i=0; i<n; i++){
            result[i] = names[pair[i][1]];
        }

        return result;

    }
}
