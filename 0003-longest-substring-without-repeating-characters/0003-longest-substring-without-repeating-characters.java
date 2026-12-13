class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int max=0,ptr=0,i=0;
        int cur=1;
        while(i<s.length()){
            char ch=s.charAt(i);
            while(set.contains(ch)){
                set.remove(s.charAt(ptr));
                ptr++;
                
                
            }
            
            set.add(ch);
            max=Math.max(max,set.size());
            i++;
        }
        
        return max;
    }
}