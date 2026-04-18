class Node{
    int data;
    Node next;
    Node(int d){ data=d; }
}

public class Q78StackUsingPointer {
    public static void main(String[] args){
        Node top=null;

        Node n=new Node(10);
        n.next=top;
        top=n;

        System.out.println(top.data);
    }
}