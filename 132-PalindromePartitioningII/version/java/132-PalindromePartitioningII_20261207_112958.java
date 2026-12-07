// Last updated: 07/12/2026, 11:29:58
1class Solution {
2    public int minCut(String s) {
3       int n=s.length();
4       boolean[][] palindrome=new boolean[n][n];
5       for(int i=n-1;i>=0;i--){
6        for(int j=i;j<n;j++){
7            if(s.charAt(i)==s.charAt(j)&& (j-i<=2||palindrome[i+1][j-1])){
8                palindrome[i][j]=true;
9            }
10        }
11       }
12       int[] dp=new int[n];
13       for(int i=0;i<n;i++){
14        dp[i]=i;
15        for(int j=0;j<n;j++){
16            if(palindrome[j][i]){
17                if(j==0){
18                    dp[i]=0;
19                }else{
20                    dp[i]=Math.min(dp[i],dp[j-1]+1);
21                }
22            }
23        }
24       }
25       return dp[n-1];
26    }
27}