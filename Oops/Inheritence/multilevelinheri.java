public class multilevelinheri {
    public static void main(String[] args) {
        Dog d1 = new Dog();
        d1.eat();
    }
}
class Animal{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathes(){
        System.out.println("breathes");
    }
}
class Mammal extends Animal{
    int sleep;
}
class Dog extends Mammal{
    void walk(){
        System.out.println("walk");
    }
}

