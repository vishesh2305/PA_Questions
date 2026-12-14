// 3159. Find Occurrences of an Element in an Array
// https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 11:58:06
// Runtime:    4 ms (beats 99.27%)
// Memory:     160 MB (beats 83.64%)
// Topics:     Array, Hash Table

class Solution {
    public int[] occurrencesOfElement(int[] nums, int[] queries, int x) {
        int[] pos = new int[nums.length];
        int count = 0;

        for(int i=0; i<nums.length; i++){
            if(nums[i] == x){
                pos[count++] = i;
            }
        }

        int[] ans = new int[queries.length];
        for(int i=0; i<queries.length; i++){
            int k = queries[i];
            if(k <= count){
                ans[i] = pos[k-1];
            }else{
                ans[i] = -1;
            }
        }

        return ans;
    }
}
