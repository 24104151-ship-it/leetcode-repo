// Last updated: 17/12/2026, 21:54:12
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
20                right=mid-1;
21
22                
23            }
24            else if (nums[mid] < target) {
25                left = mid + 1;
26            }
27            else {
28                right = mid - 1;
29            }
30        }
31
32        // Reset pointers
33        left = 0;
34        right = nums.length - 1;
35
36        // Find last occurrence
37        while (left <= right) {
38
39            int mid = left + (right - left) / 2;
40
41            if (nums[mid] == target) {
42                last = mid;
43               left =mid+1;
44            
45            }
46            else if (nums[mid] < target) {
47                left = mid + 1;
48            }
49            else {
50                right = mid - 1;
51            }
52        }
53
54        return new int[]{first, last};
55    }
56}
57