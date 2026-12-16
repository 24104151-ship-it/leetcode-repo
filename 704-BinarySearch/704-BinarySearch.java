// Last updated: 16/12/2026, 16:25:24
1class Solution{
2    public int search(int []nums,int target){
3       int left=0;
4       int  right=nums.length-1;
5       while(left<=right){
6        int mid=left+(right-left)/2;
7        if(target==nums[mid]){
8            return mid;
9
10        }
11        else if(target>nums[mid]){
12            left=mid+1;
13
14
15        }
16        else{
17            right=mid-1;
18        }
19       }
20       return -1;
21    }
22}