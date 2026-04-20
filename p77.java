public class Main {
    static int[] queue = new int[5];
    static int front = 0, rear = -1;

    static void enqueue(int x) {
        if (rear == queue.length - 1) return;
        queue[++rear] = x;
    }

    static void dequeue() {
        if (front > rear) return;
        front++;
    }

    static void display() {
        for (int i = front; i <= rear; i++) {
            System.out.print(queue[i] + " ");
        }
    }

    public static void main(String[] args) {
        enqueue(1);
        enqueue(2);
        enqueue(3);
        dequeue();
        display();
    }
}