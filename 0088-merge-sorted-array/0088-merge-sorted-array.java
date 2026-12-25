class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int ptr=nums1.length-1,i=m-1,j=n-1;
        while(i>=0 &&j>=0){
            if(nums1[i]>=nums2[j]  ){
                nums1[ptr]=nums1[i];
                
                i--;
            }else{
                nums1[ptr]=nums2[j];
                j--;
            }

            ptr--;
        }
        while(i>=0){
            nums1[ptr--]=nums1[i--];
        }
        while(j>=0){
            nums1[ptr--]=nums2[j--];
        }
    }
}