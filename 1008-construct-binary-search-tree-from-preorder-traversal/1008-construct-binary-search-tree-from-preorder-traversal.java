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
    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode a=new TreeNode(preorder[0]);
        for(int i=1;i<preorder.length;i++){
            insert(a,preorder[i]);
        }
        return a;
    }
    TreeNode insert(TreeNode node,int val){
        if(node==null) return new TreeNode(val);
        if(val<node.val){
            node.left=insert(node.left,val);
        }else{
            node.right=insert(node.right,val);
        }
        return node;
    }
}