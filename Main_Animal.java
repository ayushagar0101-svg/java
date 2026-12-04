abstract class Animal{
    void sound(){
        System.out.println("Animals sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.println("Dogs bark");
    }
}
public class Main_Animal {
public static void main(String[] args) {
    Animal a = new Dog();
    a.sound();
}
}
