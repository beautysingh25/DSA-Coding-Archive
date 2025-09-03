import java.util.Scanner;

public class numbers {
    public static void main(String[] args) {
        int n;
        int counter=1;
        System.out.print("enter number:");
        Scanner input=new Scanner(System.in);
        n=input.nextInt();

        while(counter<=n) {
            System.out.println(counter);
            counter++;
        }
            input.close();
    }
}
