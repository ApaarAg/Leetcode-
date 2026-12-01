class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<Integer> curr = new ArrayList<>();
        List<List<Integer>> result = new ArrayList<>();
        backtrack(0, candidates, target, curr, result);
        return result;
    }
    private void backtrack(int idx, int[] nums, int remain, List<Integer> curr, List<List<Integer>> result){
        if (remain==0){
            result.add(new ArrayList<>(curr));
            return;
        }
        for(int i= idx;i<nums.length;i++){
            if(nums[i]> remain){
                continue;
            }
            curr.add(nums[i]);
            backtrack(i, nums, remain-nums[i], curr, result);
            curr.remove(curr.size()-1);
        }
    }
}