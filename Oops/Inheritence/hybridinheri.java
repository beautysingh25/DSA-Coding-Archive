public class hybridinheri {
    public static void main(String[] args) {
        Cat kitty = new Cat();
        kitty.color = "black";
        System.out.println(kitty.color);
        Dog tomy = new Dog();
        tomy.eat();
        kitty.legs=4;
        System.out.println(kitty.legs);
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
class Mammal extends Animal{
    int sleep;
}
class Cat extends Mammal{
    int legs;
}
