// Last updated: 07/12/2026, 14:30:17
1class Solution {
2    public boolean isPalindrome(long num) {
3        String s = String.valueOf(num);
4        int left = 0;
5        int right = s.length() - 1;
6        while (left < right) {
7            if (s.charAt(left) != s.charAt(right)) {
8                return false;
9            }
10            left++;
11            right--;
12        }
13        return true;
14    }
15
16    public int superpalindromesInRange(String left, String right) {
17        long l = Long.parseLong(left);
18        long r = Long.parseLong(right);
19        int count = 0;
20
21        for (int i = 1; i <= 99999; i++) {
22            String firsthalf = String.valueOf(i);
23
24            String odd = firsthalf + new StringBuilder(firsthalf.substring(0, firsthalf.length() - 1)).reverse().toString();
25            long oddroot = Long.parseLong(odd);
26
27            if (oddroot <= 999999999L) {
28                long oddsquare = oddroot * oddroot;
29                if (oddsquare >= l && oddsquare <= r && isPalindrome(oddsquare)) {
30                    count++;
31                }
32            }
33
34            String even = firsthalf + new StringBuilder(firsthalf).reverse().toString();
35            long evenroot = Long.parseLong(even);
36
37            if (evenroot <= 999999999L) {
38                long evensquare = evenroot * evenroot;
39                if (evensquare >= l && evensquare <= r && isPalindrome(evensquare)) {
40                    count++;
41                }
42            }
43        }
44        return count;
45    }
46}
47
48