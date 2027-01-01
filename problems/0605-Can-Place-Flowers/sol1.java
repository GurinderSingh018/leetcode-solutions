// ==========================================================
// 605. Can Place Flowers
// Difficulty : Easy
// Language   : Java
// Solution   : #1
// Runtime    : 1 ms (Beats 100%)
// Memory     : 47.8 MB (Beats 8%)
// Link       : https://leetcode.com/problems/can-place-flowers/
// ==========================================================

class Solution {
    public boolean canPlaceFlowers(int[] arr, int n) {
       
        for(int i=0;i<arr.length;i++){
            if(i-1>=0 && arr[i-1]==1) continue;
            if(i<arr.length-1 && arr[i+1]==1) continue;
            if(arr[i]==1) continue;
            arr[i]=1;
            n--;
        }
        return n<=0;
    }
}