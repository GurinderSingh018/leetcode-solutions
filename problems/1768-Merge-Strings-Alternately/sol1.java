// ==========================================================
// 1768. Merge Strings Alternately
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 98%)
// Memory     : 42.9 MB (Beats 25%)
// Link       : https://leetcode.com/problems/merge-strings-alternately/
// ==========================================================

class Solution {
    public String mergeAlternately(String word1, String word2) {
        int m=word1.length();
        int n=word2.length();
        int i=0;
        int j=0;
        StringBuilder str= new StringBuilder();
        while(i<m && j<n){
            str.append(word1.charAt(i));
            str.append(word2.charAt(j));
            i++;
            j++;
        }
        while(i<m){
            str.append(word1.charAt(i));
            i++;
        }
        while(j<n){
            str.append(word2.charAt(j));
            j++;
        }
        return str.toString();
    }
}