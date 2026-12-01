class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result= new ArrayList<>();
        backtract(nums, 0, new ArrayList<>(),result);
        return result;
    }
    private void backtract(int[]nums, int index, List<Integer>curr, List<List<Integer>>result){
        if(index==nums.length){
            result.add(new ArrayList<>(curr));
        return; }
        backtract(nums, index+1, curr, result);
        curr.add(nums[index]);
        backtract(nums, index+1, curr, result);
        curr.remove(curr.size()-1);
        
    }
}