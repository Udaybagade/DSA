class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] ans=new int[2];
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int tar=target-nums[i];
            if(map.containsKey(tar)){
                return new int[]{map.get(tar),i};
            } 
            map.put(nums[i],i);
        }
        return ans;
    }
}