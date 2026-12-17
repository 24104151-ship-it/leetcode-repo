// Last updated: 17/12/2026, 22:54:51
1class Solution {
2    public boolean search(int[] nums, int target) {
3     boolean value=false;
4     int left=0;
5     int right=nums.length-1;
6     while(left<=right){
7        int mid=left+(right-left)/2;
8        if(nums[mid]==target){
9            return true;
10        }
11        if(nums[left] == nums[mid] && nums[mid] == nums[right]) {
12                left++;
13                right--;
14                continue;
15            }
16        if(nums[left]<=nums[mid]){
17            if(target>=nums[left]&&target<nums[mid]){
18                right=mid-1;
19            }
20            else{
21                left=mid+1;
22            }
23        }
24        else{
25            if(target>nums[mid]&&target<=nums[right]){
26                left=mid+1;
27            }
28            else{
29                right=mid-1;
30            }
31        }
32     }
33     return false;
34    }
35    }
36
37