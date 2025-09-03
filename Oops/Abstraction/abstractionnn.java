// package Abstraction;

public class abstractionnn {
    public static void main(String[] args) {
        Chicken c = new Chicken();
        c.eat();
        c.walk();
        Dog d = new Dog();
        d.eat();
        d.walk();
        System.out.println(d.color);
        d.changeColor();


    }
}
abstract class Animal{
    String color;
    Animal(){
        color= "white";
    }
    void eat(){
        System.out.println("please eat");
    }
    abstract void walk();

}
class Dog extends Animal{
    void changeColor(){
        System.out.println("black");
    }
    void walk(){
        System.out.println("can walk");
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
