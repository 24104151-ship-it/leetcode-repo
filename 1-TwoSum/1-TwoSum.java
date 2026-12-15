// Last updated: 15/12/2026, 21:24:56
1class Solution{
2    public int[] twoSum(int[] arr, int target){
3        for(int i=0;i<arr.length;i++){
4            for(int j=i+1;j<arr.length;j++){
5                if(arr[i]+arr[j]==target){
6                    return new int[]{i,j};
7                }
8            }
9        }
10   
11return new int[]{};
12}
13}
14