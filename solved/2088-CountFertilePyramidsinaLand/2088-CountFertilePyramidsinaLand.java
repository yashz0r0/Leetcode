// Last updated: 14/12/2026, 21:28:59
1class Solution {
2
3    public int countPyramids(int[][] grid) {
4        int m = grid.length,
5            n = grid[0].length;
6        int[][] f = new int[m][n];
7        int ans = 0;
8
9        // Upright pyramids
10        for (int i = m - 1; i >= 0; --i) {
11            for (int j = 0; j < n; ++j) {
12                if (grid[i][j] == 0) {
13                    f[i][j] = -1;
14                } else if (i == m - 1 || j == 0 || j == n - 1) {
15                    f[i][j] = 0;
16                } else {
17                    f[i][j] =
18                        Math.min(
19                            Math.min(f[i + 1][j - 1], f[i + 1][j]),
20                            f[i + 1][j + 1]
21                        ) + 1;
22                    ans += f[i][j];
23                }
24            }
25        }
26
27        // Inverse pyramids
28        for (int i = 0; i < m; ++i) {
29            for (int j = 0; j < n; ++j) {
30                if (grid[i][j] == 0) {
31                    f[i][j] = -1;
32                } else if (i == 0 || j == 0 || j == n - 1) {
33                    f[i][j] = 0;
34                } else {
35                    f[i][j] =
36                        Math.min(
37                            Math.min(f[i - 1][j - 1], f[i - 1][j]),
38                            f[i - 1][j + 1]
39                        ) + 1;
40                    ans += f[i][j];
41                }
42            }
43        }
44
45        return ans;
46    }
47}