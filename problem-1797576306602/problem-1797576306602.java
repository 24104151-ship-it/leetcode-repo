// Last updated: 18/12/2026, 12:15:06
1class Solution {
2    public int maxVowels(String s, int k) {
3        int count=0;
4        int max=0;
5        for(int i=0;i<k;i++){
6            char ch=s.charAt(i);
7            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
8                count++;
9            }
10            
11        }
12        max=count;
13        for(int i=k;i<s.length();i++){
14            char left=s.charAt(i-k);
15            if(left=='a'||left=='e'||left=='i'||left=='o'||left=='u'){
16                count--;
17            }
18            char right=s.charAt(i);
19            if(right=='a'||right=='e'||right=='i'||right=='o'||right=='u'){
20                count++;
21            }
22            max=Math.max(max,count);
23        }
24        return max;  
25    }
26}
27
28
29