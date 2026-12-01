// ==========================================================
// 78. Subsets
// Difficulty : Medium
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 96%)
// Memory     : 43.6 MB (Beats 68%)
// Link       : https://leetcode.com/problems/subsets/
// ==========================================================

class Solution {
    List<List<Integer>> ans;
    public List<List<Integer>> subsets(int[] nums) {
        ans=new ArrayList<>();
        backtrack(nums,0,new ArrayList<>());
        return ans;
    }
    void backtrack(int nums[],int i,ArrayList<Integer> list){
        if(i==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[i]);
        backtrack(nums,i+1,list);
        list.remove(list.size()-1);
        backtrack(nums,i+1,list);
    }
}