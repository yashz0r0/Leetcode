// Last updated: 11/12/2026, 21:28:00
1
2class Solution {
3    public String countAndSay(int n) {
4        String s = "1";
5
6        for(int i = 2; i <= n; i++) {
7            StringBuilder sb = new StringBuilder();
8
9            int j = 0;
10
11            while(j < s.length()) {
12                char ch = s.charAt(j);
13                int cnt = 0;
14
15                while(j < s.length() && s.charAt(j) == ch) {
16                    cnt++;
17                    j++;
18                }
19
20                sb.append(cnt);
21                sb.append(ch);
22            }
23
24            s = sb.toString();
25        }
26
27        return s;
28    }
29}
30