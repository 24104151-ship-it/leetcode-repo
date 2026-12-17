// Last updated: 17/12/2026, 07:15:36
1class Solution {
2    public void moveZeroes(int[] nums) {
3        int right=0;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]!=0){
6                int temp=nums[i];
7                nums[i]=nums[right];
8                nums[right]=temp;
9                right++;
10                
11
12            }
13            
14        }
15        
16        
17    }
18}