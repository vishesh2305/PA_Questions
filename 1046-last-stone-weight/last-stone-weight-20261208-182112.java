// 1046. Last Stone Weight
// https://leetcode.com/problems/last-stone-weight/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-08 18:21:12
// Runtime:    2 ms (beats 43.45%)
// Memory:     42.4 MB (beats 39.15%)
// Topics:     Array, Heap (Priority Queue)

class Solution {
    public int lastStoneWeight(int[] stones) {
        int n = stones.length;
        if(n==1){
            return stones[0];
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int i : stones){
            pq.add(i);
        }

        for(int i=0; i<n-1; i++){
            int first = pq.remove();
            int second = pq.remove();

            pq.add(Math.abs(second-first));
        }

        return pq.remove();

    }
}
