// Last updated: 17/12/2026, 21:35:35
1
2
3class Solution {
4
5    public int[] searchRange(int[] nums, int target) {
6
7        int first = -1;
8        int last = -1;
9
10        int left = 0;
11        int right = nums.length - 1;
12
13        // Find first occurrence
14        while (left <= right) {
15
16            int mid = left + (right - left) / 2;
17
18            if (nums[mid] == target) {
19                first = mid;
20                right = mid - 1;
21            }
22            else if (nums[mid] < target) {
23                left = mid + 1;
24            }
25            else {
26                right = mid - 1;
27            }
28        }
29
30        // Reset pointers
31        left = 0;
32        right = nums.length - 1;
33
34        // Find last occurrence
35        while (left <= right) {
36
37            int mid = left + (right - left) / 2;
38
39            if (nums[mid] == target) {
40                last = mid;
41                left = mid + 1;
42            }
43            else if (nums[mid] < target) {
44                left = mid + 1;
45            }
46            else {
47                right = mid - 1;
48            }
49        }
50
51        return new int[]{first, last};
52    }
53}
54