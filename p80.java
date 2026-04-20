public class Main {
    public static void main(String[] args) {
        int n = 10;
        int k = 2;

        if ((n & (1 << k)) != 0) {
            System.out.println("Set");
        } else {
            System.out.println("Not Set");
        }
    }
}