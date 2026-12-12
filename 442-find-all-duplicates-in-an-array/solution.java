// 442. Find All Duplicates in an Array
// https://leetcode.com/problems/find-all-duplicates-in-an-array/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-12 22:54:41
// Runtime:    34 ms (beats 7.38%)
// Memory:     71.3 MB (beats 23.76%)
// Topics:     Array, Hash Table, Sorting

class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i : nums){
            map.put(i, map.getOrDefault(i, 0)+1);
        }

        List<Integer> result = new ArrayList<>();

        for(int i : map.keySet()){
            if(map.get(i) > 1){
                result.add(i);
            }
        };

        return result;

    }
}
