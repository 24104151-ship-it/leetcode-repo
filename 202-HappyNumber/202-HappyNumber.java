// Last updated: 24/12/2026, 09:49:27
1import java.util.*;
2class Solution {
3    public boolean isHappy(int n) {
4        Hashtable<Integer,Integer> map=new Hashtable<>();
5        while(n!=1){
6            if(map.containsKey(n)){
7                return false;
8            }
9            map.put(n,1);
10            int sum=0;
11            while(n>0){
12                int digit=n%10;
13                sum+=digit*digit;
14                n/=10;
15            }
16            n=sum;
17
18        }
19        return true;
20
21     
22        
23    }
24}
25