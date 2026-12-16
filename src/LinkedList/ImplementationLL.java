
package LinkedList;

public class ImplementationLL {

    public static class Node {
        public Node next;
        int data;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;

        void insertAtEnd(int val) {
            Node temp = new Node(val);

            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }

            tail = temp;
        }
        void insertAtBigen(int val){
            Node temp=new Node(val);
            if(head==null){
                head=tail=temp;
            }
            else{
                temp.next=head;
                head=temp;
            }
        }

        void display(Node head) {
            while (head != null) {
                IO.println(head.data + " ");
                head = head.next;
            }
        }
    }

    static void main() {
        ImplementationLL.linkedlist list =
                new ImplementationLL.linkedlist();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtBigen(40);

        list.display(list.head);
    }
}
