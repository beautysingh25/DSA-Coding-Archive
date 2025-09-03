// package polymorphism;

public class fnOverriding {
    public static void main(String[] args) {
        Animal an = new Animal();
        an.eat();
        Dog tomy = new Dog();
        tomy.eat();
    }
}
class Animal{
    void eat(){
        System.out.println("can eat");
    }
}
class Dog extends Animal{
    void eat(){
        System.out.println("can walk");
    }
}
