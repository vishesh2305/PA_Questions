// 986. Interval List Intersections
// https://leetcode.com/problems/interval-list-intersections/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 20:13:37
// Runtime:    4 ms (beats 76.70%)
// Memory:     46.8 MB (beats 51.86%)
// Topics:     Array, Two Pointers, Sweep Line

class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        int n1 = firstList.length;
        int n2 = secondList.length;


        List<int[]> result = new ArrayList<>();

        int i=0;
        int j=0;

        while(i < n1 && j < n2){
            int start = Math.max(firstList[i][0], secondList[j][0]);
            int end = Math.min(firstList[i][1], secondList[j][1]);

            
            if(start <= end){
                result.add(new int[]{start, end});
            }

            if(firstList[i][1] < secondList[j][1]){
                i++;
            }else{
                j++;
            }

        }


        // while(i < n1){
        //     result.add(firstList[i++]);
        // }

        // while(j < n2){
        //     result.add(secondList[j++]);
        // }


        return result.toArray(new int[result.size()][]);

    }
}
