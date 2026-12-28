// Last updated: 28/12/2026, 14:21:38
1class Solution {
2    public int maxProduct(int[] nums) {
3        int n=nums.length;
4        int max=Integer.MIN_VALUE;
5        for(int i=0;i<n;i++){
6            for(int j=i+1;j<n;j++){
7                int prod=(nums[i]-1)*(nums[j]-1);
8                if(prod>max){
9                    max=prod;
10                }
11            }
12        }
13        return max;
14    }
15}