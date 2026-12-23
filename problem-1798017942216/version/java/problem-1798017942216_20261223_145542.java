// Last updated: 12/23/2026, 2:55:42 PM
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
12    public boolean isPalindrome(ListNode head) {
13       ListNode rev=null;
14       ListNode curr=head;
15       while(curr!=null){
16        ListNode newNode=new ListNode(curr.val);
17        newNode.next=rev;
18        rev=newNode;
19        curr=curr.next;
20       } 
21       ListNode p1=head;
22       ListNode p2=rev;
23       while(p1!=null&&p2!=null){
24        if(p1.val!=p2.val){
25            return false;
26        }
27        p1=p1.next;
28        p2=p2.next;
29       }
30       return true;
31    }
32}