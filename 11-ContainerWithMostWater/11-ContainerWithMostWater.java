// Last updated: 10/12/2026, 11:36:51
1import java.util.Arrays;
2
3
4class Solution {
5    public int maxArea(int[] height) {
6        int left=0;
7        int right=height.length-1;
8        int area=0;
9        int[] maximum = new int[height.length];
10
11        int k=0;
12
13        while(left<right){
14            if(height[left]<height[right]){
15            area=height[left]*(right-left);
16            maximum[k]=area;
17            k++;
18            left++;}
19            else if(height[right]<height[left]){
20                area=height[right]*(right-left);
21                maximum[k]=area;
22                k++;
23
24                right--;
25            }
26            else{
27                area=height[left]*(right-left);
28                maximum[k]=area;
29                k++;
30
31                left++;
32                right--;
33
34            }
35
36
37
38        }
39        Arrays.sort(maximum);
40
41        return maximum[maximum.length-1];
42        
43    }
44}