// ==========================================================
// 5. Longest Palindromic Substring
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 20 ms (Beats 37%)
// Memory     : 46.1 MB (Beats 33%)
// Link       : https://leetcode.com/problems/longest-palindromic-substring/
// ==========================================================

class Solution {
    public String longestPalindrome(String s) {
        if(s.length()==1) return s;
        int n=s.length();
        String ans="";
        for(int i=1;i<n;i++){
            int st=i;
            int en=i;
            while(s.charAt(st)==s.charAt(en)){
                st--;
                en++;
                if(st<0 || en>=n) break;
            }
            String pali=s.substring(st+1,en);
            if(pali.length()>ans.length()){
                ans=pali;
            }
            st=i-1;
            en=i;
            while(s.charAt(st)==s.charAt(en)){
                st--;
                en++;
                if(st<0 || en>=n) break;
            }
             pali=s.substring(st+1,en);
            if(pali.length()>ans.length()){
                ans=pali;
            }

        }
        return ans;
    }
   
}