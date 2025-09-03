// package polymorphism;

public class fnOverloading {
    public static void main(String[] args) {
        Calculator calsi = new Calculator();
        
        System.out.println(calsi.sum(3, 6));
        System.out.println(calsi.sum(6,2,2));
        System.out.println(calsi.sum((float)6.4, (float)5.2));
        
    }
}
class Calculator{
    int sum(int a,int b){
        return a+b;
    }
    int sum(int a,int b, int c){
        return a+b+c;
    }
    float sum(float a,float b){
        return a+b;
    }
}
