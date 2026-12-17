// Last updated: 17/12/2026, 14:20:59
1class Solution {
2    public int[] runningSum(int[] nums) {
3        for(int i=1;i<nums.length;i++){
4        
5               nums[i]=nums[i]+nums[i-1];
6            }
7        
8        return nums;
9        
10    }
11}