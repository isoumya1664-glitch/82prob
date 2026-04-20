public class Main {
    public static void main(String[] args) {
        String s = "a1b2c3!";
        String res = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                res += ch;
            }
        }

        System.out.println(res);
    }
}