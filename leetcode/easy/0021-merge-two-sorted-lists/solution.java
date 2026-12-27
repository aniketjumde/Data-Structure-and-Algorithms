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