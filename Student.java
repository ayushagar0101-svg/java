public class Student {
    String name;
    int rollno;
    Student(String name, int rollno){
        this.name= name;
        this.rollno = rollno;
    }
    void display(){
        System.out.println("The name is" + name);
        System.out.println("The roll number is" + rollno);
    }
    public static void main(String[] args) {
        Student s1 = new Student("Ayush", 1);
        Student s2 = new Student("Anshul", 2);
        s1.display();
        s2.display();
    }
}
