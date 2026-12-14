// 3159. Find Occurrences of an Element in an Array
// https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 11:37:11
// Runtime:    21 ms (beats 11.64%)
// Memory:     173.8 MB (beats 9.82%)
// Topics:     Array, Hash Table

class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int index = 1;
        
        for(int i=0; i<nums.length; i++){
            if(nums[i] == x){
                map.put(index++, i);
            }
        }

        int[] result = new int[queries.length];

        for(int i=0; i<queries.length; i++){
            if(map.containsKey(queries[i])){
                result[i] = map.get(queries[i]);
            }else{
                result[i] = -1;
            }
        }

        return result;

    }
}
