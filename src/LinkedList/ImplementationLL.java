
package LinkedList;

public class ImplementationLL {

    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {

        Node head = null;
        Node tail = null;
        int size = 0;

        // Insert at end
        void insertAtEnd(int val) {
            Node temp = new Node(val);

            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }

            size++;
        }

        // Insert at beginning
        void insertAtBigen(int val) {
            Node temp = new Node(val);

            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }

            size++;
        }

        // Insert at specific index
        void insertAtIndex(int val, int idx) {

            if (idx < 0 || idx > size) {
                throw new IndexOutOfBoundsException("Invalid index");
            }

            if (idx == 0) {
                insertAtBigen(val);
                return;
            }

            if (idx == size) {
                insertAtEnd(val);
                return;
            }

            Node temp = head;

            for (int i = 0; i < idx - 1; i++) {
                temp = temp.next;
            }

            Node t = new Node(val);

            t.next = temp.next;
            temp.next = t;

            size++;
        }

        // Remove first node
        public int removeFirst() {

            if (head == null) {
                throw new IllegalStateException("Linked List is empty");
            }

            Node temp = head;
            int x = temp.data;

            if (head == tail) {
                head = tail = null;
            } else {
                head = head.next;
                temp.next = null;
            }

            size--;

            return x;
        }
        //remove last

        public int removeLast() {

            if (head == null) {
                throw new IllegalStateException("Linked List is empty");
            }

            // If only one node exists
            if (head == tail) {
                int x = head.data;
                head = tail = null;
                size--;
                return x;
            }

            // Reach second-last node
            Node temp = head;

            while (temp.next != tail) {
                temp = temp.next;
            }

            int x = tail.data;

            temp.next = null;
            tail = temp;

            size--;

            return x;
        }


        // Display linked list
        void display() {

            Node temp = head;

            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }

            System.out.println("null");
        }
    }

    public static void main(String[] args) {

        linkedlist list = new linkedlist();

        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);

        list.insertAtBigen(40);

        list.insertAtIndex(45, 3);

        list.display();

        System.out.println("Removed: " + list.removeFirst());

        list.display();

        System.out.println("Size: " + list.size);
    }
}
