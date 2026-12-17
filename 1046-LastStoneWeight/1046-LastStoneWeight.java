// Last updated: 17/12/2026, 14:11:09
1
2
3class Solution {
4    public int lastStoneWeight(int[] stones) {
5
6        int n = stones.length;
7        
8
9        while (n > 1) {
10
11            // Sort the active elements
12            Arrays.sort(stones, 0, n);
13
14            // Pick the heaviest two stones
15            int x = stones[n - 2];
16            int y = stones[n - 1];
17
18            // Remove both stones
19            n = n - 2;
20
21            // If weights are different, insert the difference
22            if (x != y) {
23                stones[n] = y - x;
24                n++;
25            }
26        }
27
28        // Return the last remaining stone
29        if (n == 0) {
30            return 0;
31        }
32
33        return stones[0];
34    }
35}
36
37        
38    