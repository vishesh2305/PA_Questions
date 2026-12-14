// 1122. Relative Sort Array
// https://leetcode.com/problems/relative-sort-array/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-14 21:50:13
// Runtime:    4 ms (beats 33.33%)
// Memory:     43.7 MB (beats 11.81%)
// Topics:     Array, Hash Table, Sorting, Counting Sort, Quicksort, Bubble Sort

class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        TreeMap<Integer, Integer> map = new TreeMap<>();

        for(int i : arr1){
            map.put(i, map.getOrDefault(i, 0)+1);
        }
        int index= 0;
        for(int i=0; i<arr2.length; i++){
            int times = map.get(arr2[i]);
            map.remove(arr2[i]);
            for(int j=0; j<times; j++){
                arr1[index++] = arr2[i];
            }
        }

        int left = map.size();

        for(int key : map.keySet()){
            int times = map.get(key);

            for(int j=0; j<times; j++){
                arr1[index++] = key;
            }
        }

        return arr1;

        
    }
}
