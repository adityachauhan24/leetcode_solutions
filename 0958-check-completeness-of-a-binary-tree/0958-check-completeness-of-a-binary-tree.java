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
    public boolean isCompleteTree(TreeNode root) {
        int s=size(root);
        return help(root,1,s);
    }
    boolean help(TreeNode root,int idx,int s){
        if(root==null) return true;
        if(s<idx) return false;
        return help(root.left,2*idx,s) && help(root.right,(2*idx)+1,s);
    }
    int size(TreeNode root){
        if (root==null) return 0;
        return 1+size(root.left)+size(root.right);
    }
}