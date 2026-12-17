// 98. Validate Binary Search Tree
// https://leetcode.com/problems/validate-binary-search-tree/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-18 02:54:44
// Runtime:    0 ms (beats 100.00%)
// Memory:     44.6 MB (beats 44.39%)
// Topics:     Tree, Depth-First Search, Binary Search Tree, Binary Tree

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isValidBST(TreeNode root) {
        return isBST(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean isBST(TreeNode root, long min, long max){
        if(root==null) return true;

        if(root.val <= min || root.val >= max){
            return false;
        }

        return isBST(root.left, min, root.val) && isBST(root.right, root.val, max);
    }
}
