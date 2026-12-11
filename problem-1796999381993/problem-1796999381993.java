// Last updated: 11/12/2026, 19:59:41
1class Solution{
2    public int[] twoSum(int[] arr, int target){
3        
4   for(int i=0;i<arr.length;i++){
5    for(int j=i+1;j<arr.length;j++){
6        if(arr[i]+arr[j]==target){
7            return new int[]{i,j};
8        }
9
10        
11    }
12   
13   
14}
15return new int[]{};
16}
17}
18