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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null) return null;
        // search the node in lft sub tree
        if(key<root.val) {
            root.left= deleteNode(root.left,key);
        }
        else if (key> root.val){
            root.right= deleteNode(root.right, key);
        }
        else {
            // no child
            if(root.left==null ) return root.right;
            if(root.right==null) return root.left;
            // if(root.right==null && root.left==null) return null;
            TreeNode success= root.right;
            while(success.left!=null){
                success=success.left;
            }
            root.val= success.val;
            root.right=deleteNode(root.right, success.val);

        }
        return root;
    }
}