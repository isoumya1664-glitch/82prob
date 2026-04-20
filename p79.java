import java.util.*;

public class Main {
    public static void main(String[] args) {
        String s = "{[()]}";
        Stack<Character> st = new Stack<>();
        boolean ok = true;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            } else {
                if (st.isEmpty()) {
                    ok = false;
                    break;
                }

                char top = st.pop();

                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    ok = false;
                    break;
                }
            }
        }

        if (!st.isEmpty()) ok = false;

        System.out.println(ok ? "Balanced" : "Not Balanced");
    }
}