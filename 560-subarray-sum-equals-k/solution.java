// 560. Subarray Sum Equals K
// https://leetcode.com/problems/subarray-sum-equals-k/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 00:26:40
// Runtime:    25 ms (beats 69.49%)
// Memory:     48.7 MB (beats 7.86%)
// Topics:     Array, Hash Table, Prefix Sum

class Solution {
    public int subarraySum(int[] nums, int k) {
        int count = 0;
        int currSum = 0;

        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(0,1);

        for(int i : nums){
            currSum += i;

            int target = currSum - k;

            if(map.containsKey(target)){
                count += map.get(target);
            }

            map.put(currSum, map.getOrDefault(currSum , 0)+1);

        }

        return count;
    }
}
