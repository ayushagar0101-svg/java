
import java.util.*;

public class Calculator{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a first number");
    float n1 = sc.nextFloat();
    System.out.println("Enter an operator");
    char op = sc.next().charAt(0);
    System.out.println("Enter a second number");
    float n2 = sc.nextFloat();
    switch (op) {
        case '+':
            System.out.println("The sum is: "+ (n1+n2));
            break;
        case '-':
            System.out.println("The subtraction is: "+(n1-n2));
            break;
        case '*':
            System.out.println("The multiplication is: "+(n1*n2));
            break;
        case '/':
            if(n2!=0){
                System.out.println("the division is: "+(n1/n2));
            }
            else {
                System.out.println("The divisio is undefine" );
            }
            break;
        default:
            System.out.println("Please enter a valid input");
    }
}
}