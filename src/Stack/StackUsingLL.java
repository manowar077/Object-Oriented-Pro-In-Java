
package Stack;

public class StackUsingLL {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node top = null;

    // Push
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;
        top = newNode;

        System.out.println(data + " pushed");
    }

    // Add (Alternative of Push)
    public void add(int item) {
        push(item);
    }

    // Pop
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int value = top.data;
        top = top.next;

        return value;
    }

    // Peek
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }

        return top.data;
    }

    // Check Empty
    public boolean isEmpty() {
        return top == null;
    }

    // Display
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return;
        }

        Node temp = top;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main
    public static void main(String[] args) {

        StackUsingLL s = new StackUsingLL();

        s.push(10);
        s.push(20);
        s.push(30);

        s.add(40);

        System.out.println("\nStack Elements:");
        s.display();

        System.out.println("Top Element: " + s.peek());

        System.out.println("Removed: " + s.pop());

        System.out.println("\nAfter Pop:");
        s.display();

        System.out.println("Is Empty: " + s.isEmpty());
    }
}
