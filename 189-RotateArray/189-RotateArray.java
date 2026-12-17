// Last updated: 17/12/2026, 15:06:29
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4
5        // If k is greater than array length
6        k = k % n;
7
8        // Step 1: Reverse entire array
9        reverse(nums, 0, n - 1);
10
11        // Step 2: Reverse first k elements
12        reverse(nums, 0, k - 1);
13
14        // Step 3: Reverse remaining elements
15        reverse(nums, k, n - 1);
16    }
17
18    // Helper method to reverse array portion
19    public void reverse(int[] nums, int start, int end) {
20        while (start < end) {
21            int temp = nums[start];
22            nums[start] = nums[end];
23            nums[end] = temp;
24
25            start++;
26            end--;
27        }
28    }
29}