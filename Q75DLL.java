import java.util.*;

class Node {
    int data;
    Node prev, next;

    Node(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class Q75DLL {

    static Node head = null;

    // Insert at end
    static void insert(int val) {
        Node newNode = new Node(val);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = newNode;
        newNode.prev = temp;
    }

    // Delete a value
    static void delete(int val) {
        if (head == null) return;

        Node temp = head;

        while (temp != null && temp.data != val)
            temp = temp.next;

        if (temp == null) return;

        // deleting head
        if (temp.prev == null) {
            head = temp.next;
            if (head != null)
                head.prev = null;
            return;
        }

        // deleting middle or last
        temp.prev.next = temp.next;

        if (temp.next != null)
            temp.next.prev = temp.prev;
    }

    // Display forward
    static void displayForward() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Display backward
    static void displayBackward() {
        Node temp = head;

        if (temp == null) return;

        while (temp.next != null)
            temp = temp.next;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            insert(sc.nextInt());
        }

        System.out.println("Forward:");
        displayForward();

        System.out.print("Enter value to delete: ");
        int del = sc.nextInt();
        delete(del);

        System.out.println("After deletion (Forward):");
        displayForward();

        System.out.println("Backward:");
        displayBackward();
        sc.close();
    }
}