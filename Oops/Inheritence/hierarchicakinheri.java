public class hierarchicakinheri {
    public static void main(String[] args) {
        Bird parrot = new Bird();
        parrot.fly();
        parrot.eat();
        Dog tomy = new Dog();
        tomy.breathes();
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
class Dog extends Animal{
    void walk(){
        System.out.println("walk");
    }
}
class Bird extends Animal{
    void fly(){
        System.out.println("fly");
    }
}
