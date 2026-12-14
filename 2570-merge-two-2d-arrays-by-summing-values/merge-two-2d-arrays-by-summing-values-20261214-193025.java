// 2570. Merge Two 2D Arrays by Summing Values
// https://leetcode.com/problems/merge-two-2d-arrays-by-summing-values/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 19:30:25
// Runtime:    1 ms (beats 98.86%)
// Memory:     46.4 MB (beats 35.99%)
// Topics:     Array, Hash Table, Two Pointers

class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        List<int[]> result = new ArrayList<>();

        int n1 = nums1.length;
        int n2 = nums2.length;

        int i=0;
        int j=0;
    
        while(i < n1 && j < n2){
            int[] sub = new int[2];
            if(nums1[i][0] == nums2[j][0]){
                sub[0] = nums1[i][0];
                sub[1] = nums1[i++][1] + nums2[j++][1];
                result.add(sub);
            }else if(nums1[i][0] < nums2[j][0]){
                sub[0] = nums1[i][0];
                sub[1] = nums1[i++][1];
                result.add(sub);
            }else{
                sub[0] = nums2[j][0];
                sub[1] = nums2[j++][1];
                result.add(sub);
            }
        }

        while(i < n1){
            int[] sub = new int[2];
            sub[0] = nums1[i][0];
            sub[1] = nums1[i++][1];
            result.add(sub);
        }

        while(j < n2){
            int[] sub = new int[2];
            sub[0] = nums2[j][0];
            sub[1] = nums2[j++][1];
            result.add(sub);
        }


        return result.toArray(new int[result.size()][]);

    }
}
