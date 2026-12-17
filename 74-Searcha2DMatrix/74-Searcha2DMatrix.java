// Last updated: 17/12/2026, 22:33:32
1
2class Solution {
3    public boolean searchMatrix(int[][] matrix, int target) {
4
5        int rows = matrix.length;
6        int cols = matrix[0].length;
7
8        int left = 0;
9        int right = rows * cols - 1;
10
11        while (left <= right) {
12
13            int mid = left + (right - left) / 2;
14
15            int row = mid / cols;
16            int col = mid % cols;
17
18            if (matrix[row][col] == target) {
19                return true;
20            }
21            else if (matrix[row][col] < target) {
22                left = mid + 1;
23            }
24            else {
25                right = mid - 1;
26            }
27        }
28
29        return false;
30    }
31}
32