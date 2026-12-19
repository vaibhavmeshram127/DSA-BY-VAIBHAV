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
    int idx=0;
    public TreeNode buildTree(int[] preorder, int[] inorder){
        

        HashMap<Integer,Integer> map =new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return helper(preorder,inorder,0,inorder.length-1,map);

        
    }
    public TreeNode helper(int[] preorder,int[] inorder,int iStart,int iEnd,HashMap<Integer,Integer> map){
        if(iStart>iEnd){
            return null;
        }
        TreeNode root=new TreeNode(preorder[idx]);
        idx++;
        int i=map.get(root.val);
        root.left=helper(preorder,inorder,iStart,i-1,map);
        root.right=helper(preorder,inorder,i+1,iEnd,map);
        return root;



    }
}