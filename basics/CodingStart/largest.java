// Print the largest number among 3 numbers.

public class largest {
    public static void main(String[] args) {
        
        int a=52;
        int b=34;
        int c=9;

        if ((a>b)&&(a>c)) {
            System.out.println("Largest number="+a);
        }
        else if ((b>a)&&(b>c)) {
            System.out.println("Largest number="+b);
        }
        else
        {
            System.out.println("Largest number="+c);
        }
    }
}
