// Last updated: 28/12/2026, 12:08:00
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int reach = -1;
5
6        for (int i = 0; i < n; i++) {
7            if (lights[i] > 0) {
8                reach = Math.max(reach, i + lights[i]);
9            } else if (i <= reach) {
10                lights[i] = -1;
11            }
12        }
13
14        int left = n, gap = 0, ans = 0;
15
16        for (int i = n - 1; i >= 0; i--) {
17            if (lights[i] > 0) {
18                left = Math.min(left, i - lights[i]);
19            }
20
21            if (lights[i] == 0 && i < left) {
22                gap++;
23            } else {
24                ans += (gap + 2) / 3;
25                gap = 0;
26            }
27        }
28
29        return ans + (gap + 2) / 3;
30    }
31}