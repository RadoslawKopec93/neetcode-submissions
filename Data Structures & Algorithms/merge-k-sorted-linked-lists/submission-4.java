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
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        if (lists.length == 1) {
            return lists[0];
        }

        
        for(int i = 1; i < lists.length; i++) {

        }

        ListNode dummy = null;
        for (int i = 0; i < lists.length; i++) {
            if (dummy == null && (i+1 < lists.length)) {
                if(lists[i] == null && lists[i+1] == null) {
                    
                } else {
                dummy = merge(lists[i], lists[i + 1]);
                i++;
                }
            } else {
                if(lists[i] == null) {
                    //return null;
                } else {
                dummy = merge(dummy, lists[i]);}
            }
        }
        return dummy;
    }

    private ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = (a != null) ? a : b;
        return dummy.next;
    }
}
