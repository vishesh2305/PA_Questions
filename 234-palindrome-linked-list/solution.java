// 234. Palindrome Linked List
// https://leetcode.com/problems/palindrome-linked-list/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-15 12:15:15
// Runtime:    12 ms (beats 10.29%)
// Memory:     102.3 MB (beats 5.06%)
// Topics:     Linked List, Two Pointers, Stack, Recursion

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
    private ListNode frontPointer;
    public boolean isPalindrome(ListNode head) {
        frontPointer = head;
        return checkPalindrome(head);
    }

    private boolean checkPalindrome(ListNode currentNode){
        if(currentNode != null){
            if(!checkPalindrome(currentNode.next)){
                return false;
            }

            if(currentNode.val != frontPointer.val){
                return false;
            }

            frontPointer = frontPointer.next;

        }
        return true;

    }
}
