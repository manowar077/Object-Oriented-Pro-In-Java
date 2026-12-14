
package LinkedList;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class Main {

    static void display(Node head) {

        // Base condition
        if (head == null) {
            return;
        }

        // Print current node
        System.out.print(head.data + " ");

        // Recursive call
        display(head.next);
    }

    public static void main(String[] args) {

        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);

        a.next = b;
        b.next = c;
        c.next = d;

        display(a);
    }
}
