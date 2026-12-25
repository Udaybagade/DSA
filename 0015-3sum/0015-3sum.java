class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n - 2; i++) {
            if(nums[i]>0)break;
            if(i>0 &&nums[i]==nums[i-1])continue;
            int cur=nums[i];
            int l=i+1,r=n-1;
            while(l<r){
                int sum=cur+nums[l]+nums[r];
                if(sum>0)r--;
                else if(sum<0)l++;
                else{
                    ans.add(Arrays.asList(cur,nums[l],nums[r]));
                    while(l<r && nums[l+1]==nums[l] )l++;
                    while(l<r && nums[r-1]==nums[r] )r--;
                    l++;
                    r--;
                }
            }
        }
        return ans;
    }
}