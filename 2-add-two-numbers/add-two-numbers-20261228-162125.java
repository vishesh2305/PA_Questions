// 2. Add Two Numbers
// https://leetcode.com/problems/add-two-numbers/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-28 16:21:25
// Runtime:    2 ms (beats 99.59%)
// Memory:     46 MB (beats 54.86%)
// Topics:     Linked List, Math, Recursion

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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = new ListNode(0);
        ListNode dummy = result;
        int carry = 0;
        while(l1 != null || l2 != null){
            int sum = carry;
            if(l1!=null){
                sum+=l1.val;
                l1=l1.next;
            }
            if(l2!=null){
                sum+=l2.val;
                l2=l2.next;
            }
            carry=sum/10;
            dummy.next = new ListNode(sum%10);
            dummy=dummy.next;
        }
        if(carry!=0){
            dummy.next=new ListNode(carry);
            dummy=dummy.next;
        }
        return result.next;
    }
}
