// Last updated: 17/12/2026, 14:12:57
1
2
3class Solution {
4    public int lastStoneWeight(int[] stones) {
5
6        int n = stones.length;
7        if (n == 0) {
8            return 0;
9        }
10        
11
12        while (n > 1) {
13
14            // Sort the active elements
15            Arrays.sort(stones, 0, n);
16
17            // Pick the heaviest two stones
18            int x = stones[n - 2];
19            int y = stones[n - 1];
20
21            // Remove both stones
22            n = n - 2;
23
24            // If weights are different, insert the difference
25            if (x != y) {
26                stones[n] = y - x;
27                n++;
28            }
29        }
30
31        // Return the last remaining stone
32        if (n == 0) {
33            return 0;
34        }
35
36        return stones[0];
37    }
38}
39
40        
41    