class Solution {
    public void sortColors(int[] nums) {
        int l=0;
        int mid=0;
        int r = nums.length-1;
        while(mid<= r){
            if(nums[mid]==0){
                swap(nums, l,mid);
                mid++;
                l++;
            }else if(nums[mid]==1)mid++;
            else{
                swap(nums, r, mid);
                r--;
            }
        }
    }
    public void swap(int [] nums, int r , int l){
        int temp = nums[r];
        nums[r]= nums[l];
        nums[l]= temp;
    }
}