// Last updated: 29/12/2026, 10:11:49
1class Solution {
2    public int maxProfit(int[] prices) {
3        int n=prices.length;
4        int min=prices[0];
5        int mx=0;
6        for(int i=1;i<n;i++){
7            if(prices[i]<min){
8                min=prices[i];
9            }
10            int sp=prices[i];
11            if(sp>min){
12                int p=sp-min;
13                if(p>mx){
14                mx=p;
15               }
16            }
17        }
18        return mx;
19    }
20}