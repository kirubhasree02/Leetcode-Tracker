// Last updated: 31/12/2026, 13:59:32
1class Solution {
2    public String longestPalindrome(String s) {
3
4        int start = 0;
5        int maxLen = 0;
6
7        for (int i = 0; i < s.length(); i++) {
8
9            int len1 = expand(s, i, i);
10
11            int len2 = expand(s, i, i + 1);
12
13            int len = Math.max(len1, len2);
14
15            if (len > maxLen) {
16                maxLen = len;
17                start = i - (len - 1) / 2;
18            }
19        }
20
21        return s.substring(start, start + maxLen);
22    }
23        public int expand(String s, int left, int right) {
24
25        while (left >= 0 &&
26               right < s.length() &&
27               s.charAt(left) == s.charAt(right)) {
28
29            left--;
30            right++;
31        }
32
33        return right - left - 1;
34    }
35  }
36