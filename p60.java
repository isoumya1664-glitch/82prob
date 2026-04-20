public class Main {
    public static void main(String[] args) {
        String s = "Hello 123";
        int v = 0, c = 0, d = 0, sp = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == ' ') {
                sp++;
            } else if (ch >= '0' && ch <= '9') {
                d++;
            } else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                if ("aeiouAEIOU".indexOf(ch) != -1) {
                    v++;
                } else {
                    c++;
                }
            }
        }

        System.out.println(v + " " + c + " " + d + " " + sp);
    }
}