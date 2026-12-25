class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        boolean[] flag=new boolean[nums.length];
        per(ans,temp,nums,flag);
        return ans;
    }
    public void per(List<List<Integer>> ans,List<Integer> temp,int[] nums, boolean[] flag){
        if(temp.size()==nums.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(flag[i])continue;
            temp.add(nums[i]);
            flag[i]=true;
            per(ans,temp,nums,flag);
            temp.remove(temp.size()-1);
            flag[i]=false;
        }
        return;
    }
}