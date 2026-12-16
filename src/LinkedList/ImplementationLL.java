package LinkedList;

public class ImplementationLL {
    public static class Node{
        public Node next;
        int data;
        int Node;

        Node(int data){
            this.data=data;
        }
    }
    public static class linkedlist{
        Node head=null;
        Node tail=null;
        void insertAtEnd(int val){
            Node temp=new Node(val);
            if(head==null){
                head=temp;
                tail=temp;
            }
            else{
                tail.next=temp;
                tail=temp;
            }
        }

    }

    static void main() {
        linkedlist list =new linkedlist();
        list.add(10);
        list.add(20);
        list.add(30);
    }
}
