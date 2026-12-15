// 401. Binary Watch
// https://leetcode.com/problems/binary-watch/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-15 19:19:53
// Runtime:    1 ms (beats 99.63%)
// Memory:     42.8 MB (beats 98.21%)
// Topics:     Backtracking, Bit Manipulation

class Solution {
    private static int[] LEDS = {8,4,2,1,32,16,8,4,2,1};
    public List<String> readBinaryWatch(int turnedOn) {
        List<String> result = new ArrayList<>();

        helper(0, turnedOn, result, 0, 0);
        return result;
    }

    private void helper(int start, int remaining, List<String> result, int hours, int minutes){
        if(hours >= 12 || minutes >= 60){
            return;
        }

        if(remaining == 0){
            StringBuilder sb = new StringBuilder();
            sb.append(hours).append(":");
            if(minutes < 10){
                sb.append("0");
            }
            sb.append(minutes);
            result.add(sb.toString());
            return;
        }

        for(int i= start; i<LEDS.length; i++){
            if(i < 4){
                helper(i+1, remaining-1, result, hours+LEDS[i], minutes);
            }else{
                helper(i+1, remaining-1, result, hours, minutes+LEDS[i]);
            }
        }
    }
}
