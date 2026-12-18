// Last updated: 18/12/2026, 09:30:31
1class Solution {
2    public boolean isPerfectSquare(int num) {
3       int left=1;
4       int right=num;
5       while(left<=right){
6        int mid=left+(right-left)/2;
7        long sqrt=(long)mid*mid;
8        if(sqrt==num){
9            return true;
10        }
11        else if(sqrt<num){
12            left=mid+1;
13        }
14        else{
15            right=mid-1;
16        }
17       }
18       return false;
19    }
20}