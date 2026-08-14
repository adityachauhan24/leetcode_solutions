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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans=new ArrayList<>();
        sum(root,targetSum,ans,new ArrayList<>());
        return ans;
    }
    void sum(TreeNode root, int targetSum,List<List<Integer>> ans,List<Integer> temp){
        if(root==null) return;
        temp.add(root.val);
        if(root.left==null && root.right==null){
            if(targetSum==root.val) ans.add(new ArrayList<>(temp));
            
        }
        sum(root.left,targetSum-root.val,ans,temp);
        sum(root.right,targetSum-root.val,ans,temp);
        
        temp.remove(temp.size() - 1);
    }
}