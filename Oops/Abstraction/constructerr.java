// package Abstraction;

public class constructerr {
    public static void main(String[] args) {
        Chicken c = new Chicken();
        c.eat();
        c.walk();
        Dog d = new Dog();
        d.eat();
        d.walk();
        System.out.println(d.color);
        Puppy p = new Puppy();
    }
}
abstract class Animal{
    String color;
    Animal(){
        System.out.println("animal constructor called");
    }
    void eat(){
        System.out.println("please eat");
    }
    abstract void walk();

}
class Dog extends Animal{
    Dog(){
        System.out.println("Dog constructor called");
    }
    void changeColor(){
        System.out.println("black");
    }
    void walk(){
        System.out.println("can walk");
    }
}
class Puppy extends Dog{
    Puppy(){
        System.out.println("puppy constructor called");
    }
}

class Chicken extends Animal{
    void changeColor(){
        System.out.println("brown");
    }
    void walk(){
        System.out.println("pagla hau sala, chalte na hau");
    }
}

