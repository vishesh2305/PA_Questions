// 560. Subarray Sum Equals K
// https://leetcode.com/problems/subarray-sum-equals-k/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-11-29 15:32:35
// Runtime:    24 ms (beats 86.38%)
// Memory:     48.6 MB (beats 40.71%)
// Topics:     Array, Hash Table, Prefix Sum

class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        int count = 0;
        int currSum = 0;

        map.put(0, 1);

        for(int i : nums){
            currSum += i;

            int target = currSum - k;

            if(map.containsKey(target)){
                count+=map.get(target);
            }
            map.put(currSum, map.getOrDefault(currSum, 0)+1);
        }

        return count;
    }
}
