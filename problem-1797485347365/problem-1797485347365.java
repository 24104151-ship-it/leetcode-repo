// Last updated: 17/12/2026, 10:59:07
1class Solution {
2    public int passThePillow(int n, int time) {
3        int com=time/(n-1);
4        int rem=time%(n-1);
5        if(com%2==0)return rem+1;
6        else return n-rem;
7       
8    } 
9        
10    }
11