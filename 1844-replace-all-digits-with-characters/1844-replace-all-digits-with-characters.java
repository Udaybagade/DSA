class Solution {
    public String replaceDigits(String s) {
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if(ch>='a'&&ch<='z')ans.append(ch);
            else{
                char c=s.charAt(i-1);
                int n=ch-'0';
                ans.append((char)(c+n));
            }
        }
        return ans.toString();
    }
}