// 25. Reverse Nodes in k-Group
// https://leetcode.com/problems/reverse-nodes-in-k-group/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-15 17:52:28
// Runtime:    0 ms (beats 100.00%)
// Memory:     45.9 MB (beats 51.08%)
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
    public ListNode reverseKGroup(ListNode head, int k) {
        if(k == 1) return head;
        int nodes = 0;
        ListNode temp = head;
        while(temp != null){
            nodes++;
            temp = temp.next;
        }

        int groups = nodes/k;

        temp = head;

        ListNode prevgrouptail = null;

        while(groups-->0){
            ListNode currgrouphead = temp;
            ListNode nextgrouphead = temp;

            for(int i=0; i<k;i++){
                nextgrouphead = nextgrouphead.next;
            }

            ListNode newhead = revLL(currgrouphead, k);

            if(prevgrouptail == null){
                head = newhead;
            }else{
                prevgrouptail.next = newhead;
            }

            prevgrouptail = currgrouphead;
            currgrouphead.next = nextgrouphead;

            temp = nextgrouphead;


        }

    return head;

    }

    private ListNode revLL(ListNode head, int k){
        ListNode current = head;
        ListNode next = null;
        ListNode prev = null;

        while(k-->0){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }
}
