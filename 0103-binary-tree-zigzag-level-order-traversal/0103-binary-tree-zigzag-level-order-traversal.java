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

    public static int level(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(level(root.right),level(root.left));
    }
    public static List<Integer> print(TreeNode root,int lev,int k,List<Integer> ans){
        if(root==null) return ans;
        if(lev==k) ans.add(root.val);
        print(root.left,lev+1,k,ans);
        print(root.right,lev+1,k,ans);
        return ans;
        
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> ans=new ArrayList<>();
        int a =level(root);
        for(int i=0;i<a;i++){
            if(i%2!=0){
                List<Integer> temp = print(root,0,i,new ArrayList<>());
                Collections.reverse(temp);
                ans.add(temp);
            }else{
                ans.add(print(root,0,i,new ArrayList<>()));
            }
            
        }
        return ans;
    }
}