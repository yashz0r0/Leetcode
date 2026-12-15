// Last updated: 15/12/2026, 23:10:42
1class Solution {
2    public int[][] findFarmland(int[][] land) {
3        int m = land.length, n = land[0].length;
4        List<int[]> ans = new ArrayList<>();
5
6        for (int i = 0; i < m; i++) {
7            for (int j = 0; j < n; j++) {
8                if (land[i][j] == 0
9                        || (i > 0 && land[i - 1][j] == 1)
10                        || (j > 0 && land[i][j - 1] == 1)) {
11                    continue;
12                }
13
14                int r = i, c = j;
15                while (r + 1 < m && land[r + 1][j] == 1) r++;
16                while (c + 1 < n && land[i][c + 1] == 1) c++;
17
18                ans.add(new int[]{i, j, r, c});
19            }
20        }
21
22        return ans.toArray(new int[ans.size()][]);
23    }
24}