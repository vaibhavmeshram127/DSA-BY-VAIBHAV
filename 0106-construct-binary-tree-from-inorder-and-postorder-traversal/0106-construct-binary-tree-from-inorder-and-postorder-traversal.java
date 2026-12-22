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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        idx=postorder.length-1;
        return helper(inorder,postorder,0,postorder.length-1,map);
        
        
    }
    public TreeNode helper(int[] inorder,int[] postorder,int Pleft,int Pright,HashMap<Integer,Integer> map){
        if(Pleft>Pright){
            return null;
        }
        int i=map.get(postorder[idx]);
        TreeNode root=new TreeNode(postorder[idx]);
        idx--;
       
        root.right=helper(inorder,postorder,i+1,Pright,map);
        root.left=helper(inorder,postorder,Pleft,i-1,map);
        return root;



    }
}