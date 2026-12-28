// Last updated: 28/12/2026, 15:18:53
1class Solution {
2    boolean solve(int[] nums,int n,long target,int i,long prod1,long prod2){
3        if(i==n) return (target==prod1 && target==prod2);
4        boolean a =solve(nums,n,target,i+1,prod1*nums[i],prod2);
5        boolean b=solve(nums,n,target,i+1,prod1,prod2*nums[i]);
6        return a|b;
7    }
8    public boolean checkEqualPartitions(int[] nums, long target) {
9        return solve(nums,nums.length,target,0,1,1);
10    }
11}