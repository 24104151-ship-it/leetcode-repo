// Last updated: 24/12/2026, 10:33:37
1import java.util.*;
2class Solution {
3    public boolean containsDuplicate(int[] nums) {
4        HashSet<Integer> map=new HashSet<>();
5        for(int i=0;i<nums.length;i++){
6            if(map.contains(nums[i])){
7                return true;
8            }
9            map.add(nums[i]);
10            
11
12        }
13        return false;
14        
15    }
16}