class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
    }
}

public class Main {
    static Node top;

    static void push(int x) {
        Node n = new Node(x);
        n.next = top;
        top = n;
    }

    static void pop() {
        if (top == null) return;
        top = top.next;
    }

    static void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        push(5);
        push(10);
        push(15);
        pop();
        display();
    }
}