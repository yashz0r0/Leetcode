// Last updated: 24/12/2026, 20:17:43
1class Solution {
2    public int search(int[] nums, int target) {
3        int start = 0, end = nums.length - 1;
4
5        while (start <= end) {
6            int mid = start + (end - start) / 2;
7
8            if (nums[mid] == target) return mid;
9
10            if (nums[mid] >= nums[start]) {
11                if (target >= nums[start] && target < nums[mid]) {
12                    end = mid - 1; 
13                } else {
14                    start = mid + 1; 
15                }
16            } 
17            else {
18                if (target > nums[mid] && target <= nums[end]) {
19                    start = mid + 1; 
20                } else {
21                    end = mid - 1; 
22                }
23            }
24        }
25
26        return -1;
27    }
28}