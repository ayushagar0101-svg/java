 class Animals {
    void sound(){
        System.out.println("Animal sound");
    }
}
    class Cat extends Animals{
        void sound1() {
            System.out.println("Meow");
        }

    }
    public class Main_animals {
public static void main(String[] args) {
    Cat c = new Cat();
    c.sound();
    c.sound1();
}

}
    

