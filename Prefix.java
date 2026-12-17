import java.util.Stack;

class Prefix {

    static String infixToPrefix(String s) {

        Stack<Character> st = new Stack<>();
        String result = "";

        // Reverse the expression
        String rev = "";

        for(int i = s.length()-1; i >= 0; i--) {
            char ch = s.charAt(i);

            if(ch == '(')
                rev += ')';
            else if(ch == ')')
                rev += '(';
            else
                rev += ch;
        }

        // Convert reversed infix to postfix
        for(int i = 0; i < rev.length(); i++) {

            char ch = rev.charAt(i);

            if(Character.isLetterOrDigit(ch)) {
                result += ch;
            }

            else if(ch == '(') {
                st.push(ch);
            }

            else if(ch == ')') {
                while(!st.isEmpty() && st.peek() != '(') {
                    result += st.pop();
                }
                st.pop();
            }

            else {
                while(!st.isEmpty() && st.peek() != '(' &&
                      (priority(st.peek()) > priority(ch) ||
                      (priority(st.peek()) == priority(ch) && ch == '^'))) {

                    result += st.pop();
                }

                st.push(ch);
            }
        }

        while(!st.isEmpty()) {
            result += st.pop();
        }

        // Reverse the result
        String prefix = "";

        for(int i = result.length()-1; i >= 0; i--) {
            prefix += result.charAt(i);
        }

        return prefix;
    }

    static int priority(char ch) {

        if(ch == '^')
            return 3;

        if(ch == '*' || ch == '/')
            return 2;

        if(ch == '+' || ch == '-')
            return 1;

        return 0;
    }

    public static void main(String[] args) {

        String s = "A+B*C";

        System.out.println("Prefix: " + infixToPrefix(s));
    }
}