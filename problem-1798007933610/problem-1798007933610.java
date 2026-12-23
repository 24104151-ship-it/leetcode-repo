// Last updated: 23/12/2026, 12:08:53
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode deleteMiddle(ListNode head) {
13        ListNode slow=head;
14        ListNode fast=head;
15        ListNode prev=null;
16        if(head==null||head.next==null){
17            return head.next;
18        }
19    while(fast!=null&&fast.next!=null){
20        prev=slow;
21        slow=slow.next;
22        fast=fast.next.next;
23    }
24
25        prev.next=slow.next;
26        return head;
27    
28        
29    }
30}