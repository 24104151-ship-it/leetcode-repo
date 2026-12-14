// Last updated: 14/12/2026, 21:16:05
1class Solution{
2    public String longestCommonPrefix(String[] str){
3        String prefix="";
4        for(int i=0;i<str[0].length();i++){
5            char ch=str[0].charAt(i);
6        for(int j=1;j<str.length;j++){
7            if(i>=str[j].length()||str[j].charAt(i)!=ch){
8                return prefix;
9
10            }
11            
12        }
13         prefix=prefix+ch;
14        }
15        return prefix;
16    }
17}