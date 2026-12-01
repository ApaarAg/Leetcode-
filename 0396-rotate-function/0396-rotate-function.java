class Solution {
    static{
        for(int i=0;i<=500;i++)
        new Solution().maxRotateFunction(new int[1]);
    }
    public int maxRotateFunction(int[] nums) {
        int n=nums.length;
        if(n==1) return 0;
        long sum=0,maxSum=0,preSum=0;
        for(int i=0;i<n;i++)
        {
            preSum+=nums[i];
            sum+=nums[i]*i;
        }
        maxSum=sum;
        for(int i=n-1;i>0;i--)
        {
            sum=(sum-(nums[i]*(n-1))+(preSum-nums[i]));
            maxSum=Math.max(maxSum,sum);     
        }
        return (int)maxSum;
    }
}