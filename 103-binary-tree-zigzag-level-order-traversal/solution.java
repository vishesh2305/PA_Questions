// 103. Binary Tree Zigzag Level Order Traversal
// https://leetcode.com/problems/binary-tree-zigzag-level-order-traversal/
// Difficulty: Medium
// Language:   Java
// Submitted:  2026-12-18 03:35:40
// Runtime:    1 ms (beats 90.15%)
// Memory:     43.4 MB (beats 22.34%)
// Topics:     Tree, Breadth-First Search, Binary Tree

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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if(root==null) return result;

        Queue<TreeNode> q = new LinkedList<>();

        int level = 1;

        q.offer(root);

        while(!q.isEmpty()){
            int n = q.size();

            List<Integer> sublist = new ArrayList<>();

            for(int i=0; i<n; i++){
                TreeNode curr = q.poll();

                if(level % 2 == 0){
                    sublist.add(0, curr.val);
                }else{
                    sublist.add(curr.val);
                }

                if(curr.left != null){
                    q.offer(curr.left);
                }
                if(curr.right != null){
                    q.offer(curr.right);
                }
                
            }
            level++;
            result.add(sublist);
        }
        return result;
    }
}
