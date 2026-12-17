// 347. Top K Frequent Elements
// https://leetcode.com/problems/top-k-frequent-elements/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-18 01:45:21
// Runtime:    17 ms (beats 28.44%)
// Memory:     47 MB (beats 77.26%)
// Topics:     Array, Hash Table, Divide and Conquer, Sorting, Heap (Priority Queue), Bucket Sort, Counting, Quickselect

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i : nums){
            map.put(i , map.getOrDefault(i, 0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b) -> {
            int diff = map.get(a) - map.get(b);
            if(diff != 0){
                return diff;
            }
            return b-a;
        });

        for(int i : map.keySet()){
            pq.add(i);

            if(pq.size() > k){
                pq.remove();
            }
        }

        int[] result = new int[k];

        for(int i=0; i<k; i++){
            result[i] = pq.remove();
        }

        return result;

    }
}
