
package LinkedList;

public class nthNodeFromEnd {

    public static class Node {
        Node next;
        int data;

        Node(int data) {
            this.data = data;
        }
    }

    public static Node nthnode(Node head, int n) {

        int size = 0;
        Node temp = head;

        // Calculate linked list size
        while (temp != null) {
            size++;
            temp = temp.next;
        }

        // Validate n
        if (n <= 0 || n > size) {
            return null;
        }

        // Find position from beginning
        int m = size - n + 1;

        temp = head;

        for (int i = 1; i < m; i++) {
            temp = temp.next;
        }

        return temp;
    }

    public static void main(String[] args) {

        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        Node f = new Node(60);

        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;

        Node result = nthnode(a, 4);

        if (result != null) {
            System.out.println("Nth node from end: " + result.data);
        } else {
            System.out.println("Invalid position");
        }
    }
}
