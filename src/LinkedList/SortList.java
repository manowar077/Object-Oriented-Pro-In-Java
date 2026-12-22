package LinkedList;

public class SortList {
    public class ListNode {
       int val;
       ListNode next;
       ListNode() {}
       ListNode(int val) { this.val = val; }
       ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }

    class Solution {
        public ListNode sortList(ListNode head) {

            //base case
            if(head==null || head.next==null){
                return head;
            }
            ListNode middleNode=middleNode(head);
            ListNode headb=middleNode.next;
            middleNode.next=null;

            ListNode list1=sortList(head);
            ListNode list2=sortList(headb);
            return mergeTwoLists(list1,list2);

        }
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

            // Create dummy node
            ListNode dummy = new ListNode(-1);

            // Tail pointer
            ListNode temp = dummy;

            while (list1 != null && list2 != null) {

                if (list1.val <= list2.val) {
                    temp.next = list1;
                    list1 = list1.next;
                }
                else {
                    temp.next = list2;
                    list2 = list2.next;
                }

                temp = temp.next;
            }

            // Attach remaining nodes
            if (list1 != null) {
                temp.next = list1;
            }

            if (list2 != null) {
                temp.next = list2;
            }

            return dummy.next;
        }
        public ListNode middleNode(ListNode head) {

            ListNode slow = head;
            ListNode fast = head;

            while (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }

            return slow;
        }
    }
}
