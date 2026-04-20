public class Main {
    public static void main(String[] args) {
        String a = "abc";
        String b = "abc";
        boolean equal = true;

        if (a.length() != b.length()) {
            equal = false;
        } else {
            for (int i = 0; i < a.length(); i++) {
                if (a.charAt(i) != b.charAt(i)) {
                    equal = false;
                    break;
                }
            }
        }

        System.out.println(equal);
    }
}