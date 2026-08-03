
    public class Sudentclass {
    public static class Student{
        String name;
        int rno;
        double percent;
        final String schoolname = "RKK";
        static int nos;
        public Student(String n, int roll, double per){
            name = n;
            rno = roll;
            percent = per;
            nos++;
        }
        public static int getnos(){
            return nos;
        }

    }
   // public static void change(Student s){
     //   s.name = "ayush";
    //}
    public static void main(String[] args) {
        Student.nos = 0;
        //System.out.println(Student.getnos());
        Student s1 = new Student("Ayush",56,98.7);
        
        //System.out.println(s1.nos);
        Student s2 = new Student("pras",78,97.7);
          System.out.println("name="+s2.name);
           System.out.println("roll no = "+s2.rno);
            System.out.println("percentage= " +s2.percent);
        System.out.println(s2.nos);
    }
    
    }
   
   