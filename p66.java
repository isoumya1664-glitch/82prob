class Test {
    void change(int x) {
        x = x + 10;
    }
}

public class Main {
    public static void main(String[] args) {
        int a = 5;
        Test t = new Test();

        t.change(a);

        System.out.println(a);
    }
}