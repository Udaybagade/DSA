class Solution {
    public int maxProduct(int[] nums) {
        int res=nums[0],n=nums.length;
        int minp=res,maxp=res;
        for(int i=1;i<n;i++){
            if(minp==0)minp=1;
            if(maxp==0)maxp=1;

            int temp=maxp;
            maxp=Math.max(nums[i],Math.max(nums[i]*maxp,nums[i]*minp));
            minp=Math.min(nums[i],Math.min(nums[i]*temp,nums[i]*minp));

            res=Math.max(res,maxp);
        }
        return res;

    }
}