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
    int mark=0;
    TreeNode prev=null;
    public TreeNode insertIntoBST(TreeNode root, int val) {
        if(root==null){
            if (prev == null) {
                return new TreeNode(val);
            }
            if(mark==0){
            prev.left= new TreeNode(val);
            return prev;
        }else{
             prev.right= new TreeNode(val);
            return prev;
        }
        }
        if(val<root.val){
            prev=root;
                mark=0;
            insertIntoBST(root.left,val);
            

        }else{
            prev=root;
            mark=1;
             insertIntoBST(root.right,val);
           
        }
        return root;
    }
}