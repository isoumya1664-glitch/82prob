class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
    }
}

public class Main {
    static Node head;

    static void insert(int d) {
        Node n = new Node(d);
        n.next = head;
        head = n;
    }

    static void reverse() {
        Node prev = null, curr = head;

        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        head = prev;
    }

    static void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        insert(1);
        insert(2);
        insert(3);

        reverse();
        display();
    }
}