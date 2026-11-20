class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        int[] in = Arrays.copyOf(preorder,preorder.length);
        Arrays.sort(in);
        int n = in.length;
        return build(0,n-1,0,n-1,preorder,in);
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



