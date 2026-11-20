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
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        int preLo=0,inLo=0;
        int preHi=preorder.length-1,inHi=inorder.length-1;
        return build(preLo,preHi,inLo,inHi,preorder,inorder);
        
    }
    TreeNode build(int preLo,int preHi,int inLo,int inHi,int[] preorder, int[] inorder){
        if(preLo > preHi || inLo > inHi) return null;
        
        TreeNode node=new TreeNode(preorder[preLo]);
        int r=0;
        for(int i=inLo;i<=inHi;i++){
            if(inorder[i]==node.val){
                r=i;
                break;
            }
        }
        int ele=r-inLo;
        node.left=  build(preLo+1,preLo+ele,inLo,r-1,preorder,inorder);
        node.right= build(preLo+ele+1,preHi,r+1,inHi,preorder,inorder);
        return node;
    }
}