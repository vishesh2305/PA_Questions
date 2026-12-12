// 1431. Kids With the Greatest Number of Candies
// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-12 20:08:25
// Runtime:    1 ms (beats 99.30%)
// Memory:     43.1 MB (beats 86.86%)
// Topics:     Array

class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int maxcandies = Integer.MIN_VALUE;

        for(int i : candies){
            maxcandies = Math.max(maxcandies, i);
        }

        List<Boolean> result = new ArrayList<>();

        for(int i : candies){
            if((i+extraCandies) >= maxcandies){
                result.add(true);
            }else{
                result.add(false);
            }
        }

        return result;
    }
}
