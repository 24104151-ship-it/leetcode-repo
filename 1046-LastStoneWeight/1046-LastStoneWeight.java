// Last updated: 17/12/2026, 12:24:05
1
2
3class Solution {
4    public int lastStoneWeight(int[] stones) {
5
6        int n = stones.length;
7
8        while (n > 1) {
9
10            // Sort the active elements
11            Arrays.sort(stones, 0, n);
12
13            // Pick the heaviest two stones
14            int x = stones[n - 2];
15            int y = stones[n - 1];
16
17            // Remove both stones
18            n = n - 2;
19
20            // If weights are different, insert the difference
21            if (x != y) {
22                stones[n] = y - x;
23                n++;
24            }
25        }
26
27        // Return the last remaining stone
28        if (n == 0) {
29            return 0;
30        }
31
32        return stones[0];
33    }
34}
35
36        
37    