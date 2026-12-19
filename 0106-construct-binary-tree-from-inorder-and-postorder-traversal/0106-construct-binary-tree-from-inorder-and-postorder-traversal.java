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
        return helper(inorder,0,inorder.length-1,postorder,map);

        
    }
    public TreeNode helper(int [] inorder,int iStart,int iEnd, int[] postorder,HashMap<Integer,Integer> map){
        
        if(iStart>iEnd){
            return null;
        }
        TreeNode root=new TreeNode(postorder[idx]);
        int i=map.get(postorder[idx]);
        idx--;
        root.right=helper(inorder,i+1,iEnd,postorder,map);
        root.left=helper(inorder,iStart,i-1,postorder,map);
        
        return root;

    }
}