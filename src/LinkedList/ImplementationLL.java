
package LinkedList;

public class ImplementationLL {

    public static class Node {
        Node next;
        int data;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {

        Node head = null;
        Node tail = null;

        // Insert at end
        void insertAtEnd(int val) {
            Node temp = new Node(val);

            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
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
        }

        // Insert at specific index
        void insertAtIndex(int val, int idx) {

            if (idx < 0) {
                throw new IndexOutOfBoundsException("Invalid index");
            }

            // Insert at beginning
            if (idx == 0) {
                insertAtBigen(val);
                return;
            }

            Node temp = head;

            // Reach node at idx - 1
            for (int i = 0; i < idx - 1; i++) {
                if (temp == null) {
                    throw new IndexOutOfBoundsException("Invalid index");
                }
                temp = temp.next;
            }

            if (temp == null) {
                throw new IndexOutOfBoundsException("Invalid index");
            }

            Node t = new Node(val);

            t.next = temp.next;
            temp.next = t;

            // Update tail
            if (t.next == null) {
                tail = t;
            }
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
    }
}
