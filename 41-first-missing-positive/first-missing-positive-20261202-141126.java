// 41. First Missing Positive
// https://leetcode.com/problems/first-missing-positive/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-02 14:11:26
// Runtime:    2 ms (beats 68.42%)
// Memory:     85.2 MB (beats 52.53%)
// Topics:     Array, Hash Table

class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for(int i=0; i<n; i++){
            while(nums[i] > 0 && nums[i] <= n && nums[nums[i]-1] != nums[i]){
                int correctIndex =nums[i] - 1;

                int temp = nums[i];

                nums[i] = nums[correctIndex];

                nums[correctIndex ] = temp;
            }

        }

        for(int i=0; i<n; i++){
            if(nums[i] != i+1){
                return i+1;
            }
        }

        return n+1;
    }
}
