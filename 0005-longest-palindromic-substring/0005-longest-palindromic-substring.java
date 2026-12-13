class Solution {
    public String longestPalindrome(String s) {
        if(s == null || s.length() == 0) return "";

        int n=s.length(),max=0;
        String ans="";
        for(int i=0;i<n;i++){
            int l=i,r=i;
            while(l>=0&&r<n && s.charAt(l)==s.charAt(r)){
                if(r-l+1>max){
                    ans=s.substring(l,r+1);
                    max=r-l+1;
                }
                l--;
                r++;
            }
            l=i;
            r=i+1;
            while(l>=0&&r<n&& s.charAt(l)==s.charAt(r)){
                if(r-l+1>max){
                    ans=s.substring(l,r+1);
                    max=r-l+1;
                }
                l--;
                r++;
            }
        }
        return ans;
    }
}