// Last updated: 14/12/2026, 20:16:18
1
2class Solution {
3    public String longestCommonPrefix(String[] strs) {
4
5        String prefix = "";
6
7        for(int i = 0; i < strs[0].length(); i++) {
8
9            char ch = strs[0].charAt(i);
10
11            for(int j = 1; j < strs.length; j++) {
12
13                if(i >= strs[j].length() ||
14                   strs[j].charAt(i) != ch) {
15
16                    return prefix;
17                }
18            }
19
20            prefix = prefix + ch;
21        }
22
23        return prefix;
24    }
25}
26