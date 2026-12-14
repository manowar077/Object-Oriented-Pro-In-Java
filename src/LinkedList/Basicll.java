package LinkedList;

public class Basicll {
    //creating class blueprint
    public static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
        }

    }
    static void main() {
      Node a=new Node(5);
      Node b=new Node(3);
      Node c=new Node(4);
      Node d=new Node(9);
      Node e=new Node(8);
      Node f=new Node(16);

      a.next=b;
      b.next=c;
      c.next=d;
      d.next=e;
      e.next=f;
      Node temp=a;

      while(temp!=null){
          IO.println(temp.data+" ");
          temp=temp.next;
      }
    }
}
