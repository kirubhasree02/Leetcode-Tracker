// Last updated: 31/12/2026, 09:19:25
1class Solution {
2    public int minLength(String s) {
3      StringBuilder sb=new StringBuilder();
4      for(int i=0;i<s.length();i++){
5        char ch=s.charAt(i);
6        if(sb.length()>0){
7            char last=sb.charAt(sb.length()-1);
8            if((last=='A'&& ch=='B')||(last=='C'&&ch=='D')){
9                sb.deleteCharAt(sb.length()-1);
10                continue;
11            }
12        }
13        sb.append(ch);
14      }
15      return sb.length();
16    }
17}