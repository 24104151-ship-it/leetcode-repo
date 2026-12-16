// Last updated: 16/12/2026, 09:50:16
1class Solution {
2    public int heightChecker(int[] heights) {
3        int[] expect=heights.clone();
4        Arrays.sort(expect);
5       int  count=0;
6        for(int i=0;i<heights.length;i++){
7            if(heights[i]!=expect[i]){
8                count++;
9            }
10        }
11        return count;
12        
13    }
14}