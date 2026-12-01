
class Solution {

    public int sumOfLeftLeaves(TreeNode root) {

        if (root == null) {
            return 0;
        }

        int sum = 0;

        // Check whether left child is a leaf
        if (root.left != null) {

            if (root.left.left == null &&
                root.left.right == null) {

                sum += root.left.val;
            } 
            else {
                sum += sumOfLeftLeaves(root.left);
            }
        }

        // Always explore right subtree
        sum += sumOfLeftLeaves(root.right);

        return sum;
    }
}
