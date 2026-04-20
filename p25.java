public class Main {
    public static void main(String[] args) {
        int n = 145, temp = n, sum = 0;

        while (n > 0) {
            int d = n % 10;
            int fact = 1;

            for (int i = 1; i <= d; i++) {
                fact *= i;
            }

            sum += fact;
            n = n / 10;
        }

        if (sum == temp) {
            System.out.println("Strong");
        } else {
            System.out.println("Not Strong");
        }
    }
}