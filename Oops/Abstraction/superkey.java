public class superkey {
    public static void main(String[] args) {
        Horse h1 = new Horse();
        System.out.println(h1.color);
    }
}
class Animal{
    String color;
    Animal(){
        System.out.println("this is animal constructor.");
    }
}
class Horse extends Animal{
    Horse(){
        super();
        super.color="blue";
        System.out.println("Horse constructor is called.");
    }
}

