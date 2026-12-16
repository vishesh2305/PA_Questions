// 160. Intersection of Two Linked Lists
// https://leetcode.com/problems/intersection-of-two-linked-lists/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-16 19:29:10
// Runtime:    1 ms (beats 99.93%)
// Memory:     52.4 MB (beats 25.87%)
// Topics:     Hash Table, Linked List, Two Pointers

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if(headA == null || headB == null) return null;
        ListNode pa = headA;
        ListNode pb = headB;

        while(pa != pb){
            if(pa == null){
                pa = headB;
            }else{
                pa = pa.next;
            }

            if(pb == null){
                pb = headA;
            }else{
                pb = pb.next;
            }
        }
        return pa;
    }
}
