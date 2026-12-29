// Last updated: 29/12/2026, 13:48:13
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int max=0;
4        int count=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1){
7                count++;
8            }else{
9                count=0;
10            }
11            max=Math.max(max,count);
12        }
13        return max;
14    }
15}