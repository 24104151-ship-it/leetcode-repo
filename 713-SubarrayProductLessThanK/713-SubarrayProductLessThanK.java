// Last updated: 15/12/2026, 11:52:03
1class Solution {
2    public int numSubarrayProductLessThanK(int[] nums, int k) {
3        if(k<=1){
4            return 0;
5        }
6        int i=0;
7        int product=1;
8        int count=0;
9        for(int j=0;j<nums.length;j++){
10            product*=nums[j];
11            while(product>=k){
12                product/=nums[i];
13                i++;
14
15            }
16            count+=j-i+1;
17        }
18        return count;
19        
20    }
21}