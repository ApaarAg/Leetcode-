class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result= new ArrayList<>();
        backtrack(1, k, n, new ArrayList<>(), result);
        return result;
    }
    private void backtrack(int s, int k, int target, List<Integer>curr, List<List<Integer>> result){
        if(curr.size()==k){
            if(target ==0){
                result.add(new ArrayList<>(curr));
            }
            return;
        }
        for(int i=s; i<10;i++){
            if(i>target) continue;
            curr.add(i);
            backtrack(i+1,k, target-i, curr, result);
            curr.remove(curr.size()-1);
        }
    }
}