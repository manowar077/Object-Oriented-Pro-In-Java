package LinkedList;
public class RemoveCycle {

    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;
    private Node tail;

    // Add First
    public void addfirst(int item) {
        Node nn = new Node(item);

        if (size == 0) {
            head = tail = nn;
        } else {
            nn.next = head;
            head = nn;
        }

        size++;
    }

    // Add Last
    public void addlast(int item) {
        Node nn = new Node(item);

        if (size == 0) {
            head = tail = nn;
        } else {
            tail.next = nn;
            tail = nn;
        }

        size++;
    }

    // Create Cycle
    public void CreateCycle() {
        if (head == null || head.next == null) {
            return;
        }

        tail.next = head.next;
    }

    // Detect Cycle
    public Node hasCycle() {
        Node fast = head;
        Node slow = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;


            if (slow == fast) {
                return slow;
            }
        }

        return null;
    }
    //removal cycle
    public void RemovalCycle() {

        // Step 1: Detect cycle
        Node fast = hasCycle();

        if (fast == null) {
            System.out.println("Cycle does not exist");
            return;
        }

        // Step 2: Find cycle starting point
        Node slow = head;
        Node prev = null;

        while (slow != fast) {
            slow = slow.next;
            prev = fast;
            fast = fast.next;
        }

        // Step 3: Remove cycle
        prev.next = null;

        // Update tail
        tail = prev;

        System.out.println("Cycle removed successfully");
    }
    // Display (Safe from infinite loop)
    public void Display() {
        Node temp = head;

        for (int i = 0; i < size && temp != null; i++) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }

        System.out.println(".");
    }

    public static void main(String[] args) {

        RemoveCycle cl = new RemoveCycle();

        cl.addlast(1);
        cl.addlast(2);
        cl.addlast(3);
        cl.addlast(4);
        cl.addlast(5);
        cl.addlast(6);
        cl.addlast(7);
        cl.addlast(8);

        cl.CreateCycle();

        System.out.println("Cycle detected: " + (cl.hasCycle() != null));

        cl.RemovalCycle();

        System.out.println("Cycle detected: " + (cl.hasCycle() != null));

        cl.Display();
    }
}
