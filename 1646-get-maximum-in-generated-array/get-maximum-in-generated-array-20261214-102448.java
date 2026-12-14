// 1646. Get Maximum in Generated Array
// https://leetcode.com/problems/get-maximum-in-generated-array/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 10:24:48
// Runtime:    1 ms (beats 59.32%)
// Memory:     42.1 MB (beats 8.76%)
// Topics:     Array, Simulation

class Solution {
    public int getMaximumGenerated(int n) {

        if(n==0){
            return 0;
        }
        int[] list = new int[n+1];

        list[0] = 0;
        list[1] = 1;

        int maxel = list[1];

        for(int i=2; i<list.length; i++){
            int half = i/2;
            if(i % 2 == 0){
                list[i] = list[half];
            }else{
                list[i] = (list[half] + list[half+1]);
            }

            maxel = Math.max(list[i], maxel);
        }

        return maxel;

    }
}
