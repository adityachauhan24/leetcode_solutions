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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int poLo=0,inLo=0;
        int poHi=postorder.length-1,inHi=inorder.length-1;
        return build(poLo,poHi,inLo,inHi,inorder,postorder);
        
    }
    TreeNode build(int poLo,int poHi,int inLo,int inHi,int[] inorder, int[] postorder){
        if(poLo > poHi || inLo > inHi) return null;
        
        TreeNode node=new TreeNode(postorder[poHi]);
        int r=0;
        for(int i=inLo;i<=inHi;i++){
            if(inorder[i]==node.val){
                r=i;
                break;
            }
        }
        int ele=r-inLo;
        node.left=  build(poLo,poLo+ele-1,inLo,r-1,inorder,postorder);
        node.right= build(poLo+ele,poHi-1,r+1,inHi,inorder,postorder);
        return node;
    }
}