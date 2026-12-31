// Last updated: 31/12/2026, 14:29:54
1class Solution {
2    public boolean checkInclusion(String s1, String s2) {
3
4        int n = s1.length();
5        int m = s2.length();
6
7        if (n > m) {
8            return false;
9        }
10
11        int[] count1 = new int[26];
12        int[] count2 = new int[26];
13
14        for (int i = 0; i < n; i++) {
15            count1[s1.charAt(i) - 'a']++;
16            count2[s2.charAt(i) - 'a']++;
17        }
18
19        if (Arrays.equals(count1, count2)) {
20            return true;
21        }
22
23        for (int i = n; i < m; i++) {
24
25            count2[s2.charAt(i) - 'a']++;
26
27            count2[s2.charAt(i - n) - 'a']--;
28
29            if (Arrays.equals(count1, count2)) {
30                return true;
31            }
32        }
33
34        return false;
35    }
36}