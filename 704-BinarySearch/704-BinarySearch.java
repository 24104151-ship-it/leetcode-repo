// Last updated: 16/12/2026, 16:11:47
1class Solution{
2    public int search(int []nums,int target){
3        int left=0;
4        int right=nums.length-1;
5        
6        while(left<=right){
7            int mid=left+(right-left)/2;
8            if(target==nums[mid]){
9                return mid;
10            }
11            else if(target>nums[mid]){
12                left=mid+1;
13            }else{
14                right=mid-1;
15            }
16            
17            
18        }
19        return -1;}}