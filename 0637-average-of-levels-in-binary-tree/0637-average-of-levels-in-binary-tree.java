
class Solution {

    public List<Double> averageOfLevels(TreeNode root) {

        List<Double> result = new ArrayList<>();
        List<Long> sum = new ArrayList<>();
        List<Integer> count = new ArrayList<>();

        dfs(root, 0, sum, count);

        for (int i = 0; i < sum.size(); i++) {
            result.add((double) sum.get(i) / count.get(i));
        }

        return result;
    }

    private void dfs(TreeNode root, int level,
                     List<Long> sum, List<Integer> count) {

        if (root == null) return;

        // First time visiting this level
        if (level == sum.size()) {
            sum.add(0L);
            count.add(0);
        }

        sum.set(level, sum.get(level) + root.val);
        count.set(level, count.get(level) + 1);

        dfs(root.left, level + 1, sum, count);
        dfs(root.right, level + 1, sum, count);
    }
}
