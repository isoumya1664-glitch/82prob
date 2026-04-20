public class Main {
    static int[] stack = new int[5];
    static int top = -1;

    static void push(int x) {
        if (top == stack.length - 1) return;
        stack[++top] = x;
    }

    static void pop() {
        if (top == -1) return;
        top--;
    }

    static void display() {
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
    }

    public static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        pop();
        display();
    }
}