// Last updated: 15/12/2026, 11:32:30
1class Solution {
2    public int minSubArrayLen(int target, int[] nums) {
3        int i=0;
4        int sum=0;
5        int min=Integer.MAX_VALUE;
6        for(int j=0;j<nums.length;j++){
7            sum+=nums[j];
8            while(sum>=target){
9                min=Math.min(min,j-i+1);
10                sum-=nums[i];
11                i++;
12            }
13        }
14        return min==Integer.MAX_VALUE?0:min;
15        
16    }
17}