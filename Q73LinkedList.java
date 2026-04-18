import java.util.*;

class Node{
    int data;
    Node next;
    Node(int d){ data=d; }
}

public class Q73LinkedList {

    static Node head=null;

    static void insert(int val){
        Node n = new Node(val);
        if(head==null){ head=n; return; }
        Node t=head;
        while(t.next!=null) t=t.next;
        t.next=n;
    }

    static void display(){
        Node t=head;
        while(t!=null){
            System.out.print(t.data+" ");
            t=t.next;
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for(int i=0;i<n;i++)
            insert(sc.nextInt());

        display();
        sc.close();
    }
}