// ==========================================================
// 300. Longest Increasing Subsequence
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 386 ms (Beats 12%)
// Memory     : 236.5 MB (Beats 21%)
// Link       : https://leetcode.com/problems/longest-increasing-subsequence/
// ==========================================================

class Solution {
    public int lengthOfLIS(int[] nums) {
        int n=nums.length;
        int dp[][]=new int[n][n+1];
         for(int i=0;i<n;i++) Arrays.fill(dp[i],-1);
         return backtrack(0,-1,dp,nums);
    }
    int backtrack(int i,int prev,int dp[][],int nums[]){
        if(i==nums.length) return 0;
        if(dp[i][prev+1]!=-1) return dp[i][prev+1];
        int len=backtrack(i+1,prev,dp,nums);
        if(prev==-1 || nums[i]>nums[prev]){
            len=Math.max(len,1+backtrack(i+1,i,dp,nums));
        }
        return dp[i][prev+1]=len;
    }
}