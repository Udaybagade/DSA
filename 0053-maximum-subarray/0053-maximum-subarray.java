class Solution {
    public int maxSubArray(int[] nums) {
        int maxS=Integer.MIN_VALUE,sum=0;

        for(int i:nums){
            sum+=i;
            if(sum>maxS)maxS=sum;
            if(sum<0)sum=0;
        }
        return maxS;
    }
}