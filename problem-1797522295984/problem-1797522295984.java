// Last updated: 17/12/2026, 21:14:55
1class Solution {
2    public int findNumbers(int[] nums) {
3        int count=0;
4        for(int i=0;i<nums.length;i++){
5            int num=nums[i];
6            int digit=0;
7        while(num>0){
8            num=num/10;
9            digit++;}
10        
11        if(digit%2==0){
12            count++;
13        }
14    }
15    return count;
16}
17}