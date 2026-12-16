import java.util.Stack;
public class Postfix_infix {




    static int priority(char ch) {

        if (ch == '^')
            return 3;

        if (ch == '*' || ch == '/')
            return 2;

        if (ch == '+' || ch == '-')
            return 1;

        return -1;
    }

    public static void main(String[] args) {

        String s = "A+B*C";

        Stack<Character> st = new Stack<>();

        String result = "";

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // If operand
            if (Character.isLetterOrDigit(ch)) {
                result += ch;
            }

            // If opening bracket
            else if (ch == '(') {
                st.push(ch);
            }

            // If closing bracket
            else if (ch == ')') {

                while (!st.isEmpty() && st.peek() != '(') {
                    result += st.pop();
                }

                st.pop();
            }

            // If operator
            else {

                while (!st.isEmpty() &&
                       priority(st.peek()) >= priority(ch)) {

                    result += st.pop();
                }

                st.push(ch);
            }
        }

        // Pop remaining operators
        while (!st.isEmpty()) {
            result += st.pop();
        }

        System.out.println("Postfix: " + result);
    }
}
