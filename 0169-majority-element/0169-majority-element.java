class Solution {
    public int majorityElement(int[] nums) {
        int candidate=nums[0],cnt=1,n=nums.length;
        for(int i=1;i<n;i++){
            if(candidate==nums[i])cnt++;
            else cnt--;

            if(cnt>n/2)return candidate;
            if(cnt==0){
                candidate=nums[i];
                cnt++;
            }
        }
        return candidate;
    }
}