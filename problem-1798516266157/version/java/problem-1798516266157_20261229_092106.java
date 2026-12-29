// Last updated: 29/12/2026, 09:21:06
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int n= nums.length;
4        int j=0;
5        for(int i=0;i<n;i++){
6            if(nums[i]!=val){
7                 nums[j]=nums[i];
8                 j++;
9            }
10        }
11        return j;
12    }
13}