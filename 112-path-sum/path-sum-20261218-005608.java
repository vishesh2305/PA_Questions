// 112. Path Sum
// https://leetcode.com/problems/path-sum/
// Difficulty: Easy
// Language:   Java
// Submitted:  2026-12-18 00:56:08
// Runtime:    0 ms (beats 100.00%)
// Memory:     44.6 MB (beats 14.65%)
// Topics:     Tree, Depth-First Search, Breadth-First Search, Binary Tree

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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if(root==null) return false;

        if(root.left == null && root.right == null){
            if(targetSum == root.val){
                return true;
            }
            return false;
        }
        int remaining = targetSum - root.val;
        if(hasPathSum(root.left, remaining)==true || hasPathSum(root.right, remaining) == true){
            return true;
        }
        return false;
    }
}
