// 206. Reverse Linked List
// https://leetcode.com/problems/reverse-linked-list/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-10 11:16:41
// Runtime:    0 ms (beats 100.00%)
// Memory:     43.5 MB (beats 81.68%)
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

        ListNode newHead = reverseList(head.next);

        head.next.next = head;

        head.next = null;

        return newHead;
    }
}
