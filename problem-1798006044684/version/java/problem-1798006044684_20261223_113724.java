// Last updated: 12/23/2026, 11:37:24 AM
1class Solution {
2    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
3
4        if (list1 == null) return list2;
5        if (list2 == null) return list1;
6
7        if (list1.val < list2.val) {
8            list1.next = mergeTwoLists(list1.next, list2);
9            return list1;
10        } else {
11            list2.next = mergeTwoLists(list1, list2.next);
12            return list2;
13        }
14    }
15}