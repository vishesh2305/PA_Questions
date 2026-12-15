// 206. Reverse Linked List
// https://leetcode.com/problems/reverse-linked-list/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-15 11:44:33
// Runtime:    0 ms (beats 100.00%)
// Memory:     43.9 MB (beats 13.35%)
// Topics:     Linked List, Recursion

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next == null){
            return head;
        }

        ListNode current = head;
        ListNode prev = null;
        ListNode next = null;

        while(current != null){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;

    }
}
