
import java.util.Scanner;

class StudentDetails{
    String name;
    int rollno;
    StudentDetails(String name,int rollno){
        this.name= name;
        this.rollno = rollno;
    }
    void display(){
        System.out.println(name);
        System.out.println(rollno);
    }
}

public class detaik {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        int rollno = sc.nextInt();
        StudentDetails s = new StudentDetails(name, rollno);
        s.name = name;
        s.rollno = rollno;
        s.display();
    }
}
