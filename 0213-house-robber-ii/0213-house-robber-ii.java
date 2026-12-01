class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1) return nums[0];
        int case1= robRange(nums,0,n-2);
        int case2= robRange(nums, 1, n-1);
        return Math.max(case1, case2);
    }
    private int robRange(int []nums, int s, int end){
        int p2=0;
        int p1=0;
        for(int i=s; i<=end;i++){
            int curr= Math.max(nums[i]+p2, p1);
            p2=p1;p1=curr;
        }return p1;
    }
}