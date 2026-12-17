class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[]next=new int[128];
        int maxLength =0;
        for(int left=0,right=0;right<s.length();right++){
            char c=s.charAt(right);
            left=Math.max(left,next[c]);
            next[c]=right+1;
            maxLength = Math.max(maxLength,right-left+1);
        }       
        return maxLength; 
    }
}