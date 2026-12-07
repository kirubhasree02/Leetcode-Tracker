// Last updated: 07/12/2026, 12:31:05
1import java.util.*;
2class Solution {
3
4    public boolean isPalindrome(String s) {
5
6        int left = 0;
7        int right = s.length() - 1;
8
9        while (left < right) {
10
11            if (s.charAt(left) != s.charAt(right)) {
12                return false;
13            }
14
15            left++;
16            right--;
17        }
18
19        return true;
20    }
21
22    public List<List<Integer>> palindromePairs(String[] words) {
23
24        List<List<Integer>> res = new ArrayList<>();
25
26        Map<String, Integer> map = new HashMap<>();
27
28        for (int i = 0; i < words.length; i++) {
29            map.put(words[i], i);
30        }
31
32        for (int i = 0; i < words.length; i++) {
33
34            String word = words[i];
35
36            for (int j = 0; j <= word.length(); j++) {
37
38                String left = word.substring(0, j);
39                String right = word.substring(j);
40                if (isPalindrome(left)) {
41
42                    String reverseright =
43                        new StringBuilder(right).reverse().toString();
44
45                    if (map.containsKey(reverseright)) {
46
47                        int index = map.get(reverseright);
48
49                        if (index != i) {
50                            res.add(Arrays.asList(index, i));
51                        }
52                    }
53                }
54                if (j < word.length() && isPalindrome(right)) {
55
56                    String reverseleft =
57                        new StringBuilder(left).reverse().toString();
58
59                    if (map.containsKey(reverseleft)) {
60
61                        int index = map.get(reverseleft);
62
63                        if (index != i) {
64                            res.add(Arrays.asList(i, index));
65                        }
66                    }
67                }
68            }
69        }
70
71        return res;
72    }
73}
74