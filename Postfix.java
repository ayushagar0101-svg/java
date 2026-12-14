import java.util.Stack;

public class Postfix {
    public static void main(String[] args) {
        String exp = "2+3*4";

        // Infix to postfix
        Stack<Character> s = new Stack<>();
        String post = " ";
        for(int i = 0;i<exp.length();i++){
            char ch = exp.charAt(i);
            if(Character.isDigit(ch)){
                post+=ch;
            }else{
                while(!s.isEmpty() && (s.peek()=='*'|| s.peek()=='/')){
                    post = post + s.pop();
                }
                s.push(ch);
            }
        }
        while(!s.isEmpty()){
            post+=s.pop();

        }
        System.out.println("Postfix: "+post);

        //Postfix Evalution

        Stack<Integer> st = new Stack<>();
        for(int i = 0;i<post.length();i++){
            char ch = post.charAt(i);
            if(Character.isDigit(ch)){
                st.push(ch-'0');
            }else{
                int b = st.pop();
                int a = st.pop();
                if(ch=='+')
                    st.push(a+b);
                else if(ch=='+')
                st.push(a-b);
            else if(ch=='*')
                st.push(a*b);
            else if(ch=='/')
                st.push(a/b);
            }
        }
        System.out.println("Result: "+st.pop());
    }
}
