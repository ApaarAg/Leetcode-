class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> result= new ArrayList<>();
        List<Integer>curr= new ArrayList<>();
        Arrays.sort(nums);
        backtrack(0, nums, curr, result);
        return result;
    }
    private void backtrack(int s, int[]nums, List<Integer> curr, List<List<Integer>> result){
        result.add(new ArrayList<>(curr));

        for(int i=s; i<nums.length;i++){
            if(i>s && nums[i]==nums[i-1]){
                continue;
            }
            curr.add(nums[i]);
            backtrack(i+1, nums, curr, result);
            curr.remove(curr.size()-1);

        }
    }
}