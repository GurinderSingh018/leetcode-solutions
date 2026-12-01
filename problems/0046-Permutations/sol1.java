// ==========================================================
// 46. Permutations
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 3 ms (Beats 9%)
// Memory     : 44.5 MB (Beats 97%)
// Link       : https://leetcode.com/problems/permutations/
// ==========================================================

class Solution {
List<List<Integer>> list;
    public List<List<Integer>> permute(int[] nums) {
        list=new ArrayList<>();
        boolean vis[]=new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),vis);
        return list;
    }
    void backtrack(int nums[],List<Integer> ans,boolean vis[]){
        if(nums.length==ans.size()){
            list.add(new ArrayList<>(ans));
            return;
        }
        for(int j=0;j<nums.length;j++){
          if(!vis[j]) {
               ans.add(nums[j]);
               vis[j]=true;
               backtrack(nums,ans,vis);
              ans.remove(ans.size()-1);
              vis[j]=false;
               }
            
        }
    }
}