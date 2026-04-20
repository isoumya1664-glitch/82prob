public class Main {
    public static void main(String[] args) {
        String s = "hello";
        int count = 0;

        for (char c : s.toCharArray()) {
            count++;
        }

        System.out.println(count);
    }
}