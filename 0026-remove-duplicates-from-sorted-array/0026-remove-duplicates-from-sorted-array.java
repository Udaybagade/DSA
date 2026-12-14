class Solution {
    public int removeDuplicates(int[] nums) {
        int ptr=1,i=1;
        while(i<nums.length){
            if(nums[i]==nums[i-1]){
                i++;
                continue;
            }
            nums[ptr++]=nums[i++];
        }
        return ptr;
    }
}