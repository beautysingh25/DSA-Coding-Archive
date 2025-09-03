import java.util.Scanner;
public class fd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
    
        while (true) {
            System.out.print("Enter number (or -1 to exit): ");
            int num = input.nextInt();
    
            if (num == -1) {
                // Exit condition
                break;
            }
            if (num % 10 == 0) {
                // Skip multiples of 10
                continue;
            }
            // Display numbers that are not multiples of 10
            System.out.println("You entered: " + num);
            }
    
        input.close();
        }
    
}


