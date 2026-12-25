class Solution {
    public void sortColors(int[] nums) {
        int n=nums.length,l=0,r=n-1;
        int ptr=0;
        while(ptr<=r){
            if(nums[ptr]==0){
                swap(ptr,l,nums);
                l++;
                ptr++;
            }
            else if(nums[ptr]==2){
                swap(ptr,r,nums);
                
                r--;
            }else if(nums[ptr]==1){
                ptr++;
            }
        }
    }
    public void swap(int ptr,int l,int[] nums){
        int temp=nums[ptr];
        nums[ptr]=nums[l];
        nums[l]=temp;
    }
}