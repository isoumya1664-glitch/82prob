class Node {
    int data;
    Node prev, next;

    Node(int d) {
        data = d;
    }
}

public class Main {
    static Node head;

    static void insert(int d) {
        Node n = new Node(d);

        if (head == null) {
            head = n;
            return;
        }

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = n;
        n.prev = temp;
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
        display();
    }
}