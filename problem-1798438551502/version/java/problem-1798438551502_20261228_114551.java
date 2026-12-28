// Last updated: 28/12/2026, 11:45:51
1class Solution {
2    public int arraySign(int[] nums) {
3        int prod=1;
4        for(int i :nums){
5            if(prod<0) prod=-1;
6            if(prod>0) prod=1;
7            prod*=i;
8        }
9        if(prod==0){
10            return 0;
11        } else if(prod<0){
12            return -1;
13        }else {
14            return 1;
15        }
16    }
17}