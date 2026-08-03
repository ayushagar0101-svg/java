
import java.util.ArrayList;
import java.util.Scanner;
class Student {
    String name;
    int id;
    Student(String name, int id){
        this.name= name;
        this.id = id;
    }
    String get_name(){
        return name;
    }
    int get_id(){
    return  id;
   }
   void display(){
    System.out.println("Name: "+name);
    System.out.println("ID: "+id);
   }
}
public class main {
   public static void main(String[] args) {
    ArrayList<Student> students = new ArrayList<>();
    Scanner sc = new Scanner(System.in); 
    while(true){
        System.out.println("Enter 1 to add student, 2 to display students, 3 to search student, 4 to exit");
        int choice = sc.nextInt();
        sc.nextLine(); 
        if(choice == 1){
            System.out.println("Enter student name:");
            String name = sc.nextLine();
            System.out.println("Enter student ID:");
            int id = sc.nextInt();
            sc.nextLine(); 
            Student student = new Student(name, id);
            students.add(student);
        } else if(choice == 2){
            for(Student student : students){
                student.display();
                System.out.println("-----");
            }
        }
         
               else if(choice ==3){
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.get_id() == searchId) {
                            s.display();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;
                }
        else if(choice == 4){
            break;
        } else {
            System.out.println("Invalid choice. Please try again.");
        }
             
}    
}
}