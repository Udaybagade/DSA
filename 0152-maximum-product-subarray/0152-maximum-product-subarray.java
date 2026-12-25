class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0];
        int maxp=res,minp=res,n=nums.length;
        for(int i=1;i<n;i++){
            if(maxp==0)maxp=1;
            if(minp==0)minp=1;
            int temp=maxp;
            maxp=Math.max(nums[i],Math.max(nums[i]*maxp,nums[i]*minp));
            minp=Math.min(nums[i],Math.min(nums[i]*temp,nums[i]*minp));
            res=Math.max(res,maxp);
        }
        return res;
    }
}