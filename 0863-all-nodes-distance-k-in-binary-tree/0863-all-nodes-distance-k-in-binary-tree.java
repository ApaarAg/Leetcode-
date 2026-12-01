
class Solution {

    Map<TreeNode, TreeNode> parent = new HashMap<>();

    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        List<Integer> result = new ArrayList<>();

        // Step 1: Store parent of every node
        findParent(root, null);

        // Step 2: BFS starting from target
        Queue<TreeNode> q = new LinkedList<>();
        Set<TreeNode> visited = new HashSet<>();

        q.offer(target);
        visited.add(target);

        int distance = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            if (distance == k) {
                while (!q.isEmpty()) {
                    result.add(q.poll().val);
                }
                return result;
            }

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                // Left child
                if (curr.left != null && visited.add(curr.left)) {
                    q.offer(curr.left);
                }

                // Right child
                if (curr.right != null && visited.add(curr.right)) {
                    q.offer(curr.right);
                }

                // Parent
                TreeNode p = parent.get(curr);

                if (p != null && visited.add(p)) {
                    q.offer(p);
                }
            }

            distance++;
        }

        return result;
    }

    // Store parent references
    private void findParent(TreeNode root, TreeNode p) {

        if (root == null) return;

        parent.put(root, p);

        findParent(root.left, root);
        findParent(root.right, root);
    }
}
