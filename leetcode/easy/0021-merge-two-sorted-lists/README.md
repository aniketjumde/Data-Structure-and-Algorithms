# Merge Two Sorted Lists

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return *the head of the merged linked list*.

 

 **Example 1:** 

```
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]

```

 **Example 2:** 

```
Input: list1 = [], list2 = []
Output: []

```

 **Example 3:** 

```
Input: list1 = [], list2 = [0]
Output: [0]

```

 

 **Constraints:** 

- The number of nodes in both lists is in the range `[0, 50]`.
- `-100 <= Node.val <= 100`
- Both `list1` and `list2` are sorted in **non-decreasing** order.

## Solution

**Language:** Java  
**Runtime:** 7 ms (beats 0.61%)  
**Memory:** 44.5 MB (beats 8.61%)  
**Submitted:** 2026-12-27T10:39:26.969Z  

```java
/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

             LinkedList<ListNode> list = new LinkedList<>();

        // Add all nodes from list1
        while (list1 != null) {
            list.add(list1);
            list1 = list1.next;
        }

        // Add all nodes from list2
        while (list2 != null) {
            list.add(list2);
            list2 = list2.next;
        }

        // Handle empty linked lists
        if (list.isEmpty()) {
            return null;
        }

        // Sort nodes according to their values
        Collections.sort(list, Comparator.comparingInt(node -> node.val));

        // Reconnect the original nodes
        ListNode head = list.removeFirst();
        ListNode tail = head;

        while (!list.isEmpty()) {
            tail.next = list.removeFirst();
            tail = tail.next;
        }

        tail.next = null;

        return head;
     
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/merge-two-sorted-lists/)