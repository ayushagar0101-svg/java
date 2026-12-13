import java.util.Stack;

public class Valid_partheses {
    public static void main(String[] args) {
        String str = "{[()]}";
        Stack<Character> stack = new Stack<>();
        boolean ans = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '{' || ch == '[' || ch == '(') {
                stack.push(ch);
            } else if (ch == '}' || ch == ']' || ch == ')') {
                if (stack.isEmpty()) {
                    ans = false;
                    break;
                }
                char top = stack.pop();
                if ((ch == '}' && top != '{')
                        || (ch == ']' && top != '[')
                        || (ch == ')' && top != '(')) {
                    ans = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            ans = false;
        }

        System.out.println(ans);
        if (ans) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}
