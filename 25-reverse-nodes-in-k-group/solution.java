// 25. Reverse Nodes in k-Group
// https://leetcode.com/problems/reverse-nodes-in-k-group/
// Difficulty: Hard
// Language:   Java
// Submitted:  2026-12-15 17:40:32
// Runtime:    1 ms (beats 42.73%)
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
        if(k== 1) return head;

        int n = 0;

        ListNode temp = head;

        while(temp != null){
            n++;
            temp = temp.next;
        }

        temp = head;
        int groups = n / k;
        ListNode prevgrouptail = null;
        while(groups-->0){
            ListNode currgrouphead = temp;
            ListNode nextgrouphead = temp;

            for(int i=0; i<k; i++){
                nextgrouphead = nextgrouphead.next;
            }

            ListNode newhead = revList(currgrouphead, k);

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

    private ListNode revList(ListNode head, int k){
        ListNode current = head;
        ListNode prev = null;
        ListNode next = null;
        while(k-->0){
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        return prev;
    }
}
