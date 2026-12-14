// 148. Sort List
// https://leetcode.com/problems/sort-list/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-14 23:46:10
// Runtime:    13 ms (beats 24.89%)
// Memory:     66.1 MB (beats 5.34%)
// Topics:     Linked List, Two Pointers, Divide and Conquer, Sorting, Merge Sort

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
    public ListNode sortList(ListNode head) {
        ListNode temp = head;
        int n = 0;

        while(temp != null){
            temp = temp.next;
            n++;
        }

        int[] nums = new int[n];
        temp = head;

        for(int i=0; i<n; i++){
            nums[i] = temp.val;
            temp = temp.next;
        }

        merge(nums, 0, n-1);

        ListNode dummy = new ListNode(0);
        ListNode result = dummy;

        for(int i=0; i<n; i++){
            result.next = new ListNode(nums[i]);
            result = result.next;
        }

        return dummy.next;

    }

    private void merge(int[] nums, int left , int right){
        if(left < right){
            int mid = left + (right - left)/2;

            merge(nums, left, mid);
            merge(nums, mid+1, right);

            mergeSort(nums, left, mid, right);
        }
    }

    private void mergeSort(int[] nums, int left,int mid, int right){
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1];
        int[] R = new int[n2];


        for(int i=0; i<n1; i++){
            L[i] = nums[left + i ];
        }

        for(int i=0; i<n2; i++){
            R[i] = nums[mid + i + 1];
        }

        int i=0;
        int j=0;
        int k = left;

        while(i < n1 && j < n2){
            if(L[i] <= R[j]){
                nums[k++] = L[i++];
            }else{
                nums[k++] = R[j++];
            }
        }

        while(i < n1){
            nums[k++] = L[i++];
        }

        while(j < n2){
            nums[k++] = R[j++];
        }

    }
}
