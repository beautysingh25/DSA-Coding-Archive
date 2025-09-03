public class inheritenceee {
    public static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();  
    }
}

// Base Class---
class Animal{
    String color;

    void eat(){
        System.out.println("eats");
    }
    void breathes(){
        System.out.println("breathes");
    }
}

// Derived Class/Sub Class---
class Fish extends Animal{
    int fins;

    void swims(){
        System.out.println("swims");
    }
}
