// ==========================================================
// 300. Longest Increasing Subsequence
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 169 ms (Beats 19%)
// Memory     : 236.9 MB (Beats 6%)
// Link       : https://leetcode.com/problems/longest-increasing-subsequence/
// ==========================================================

class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int dp[][]=new int[n+1][n+1];
        for(int i=n-1;i>=0;i--){
            for(int prev=n;prev>=0;prev--){
                int len=dp[i+1][prev];
                if(prev==0 || nums[i]>nums[prev-1]){
                    len=Math.max(len,1+dp[i+1][i+1]);
                }
                dp[i][prev]=len;
            }
        }
         return dp[0][0];
    }
   
}