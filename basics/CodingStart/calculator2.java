import java.util.Scanner;

public class calculator2 {
    public static void main(String[] args) {

        int num1,num2;
        char ch;

    System.out.print("enter first number:");
    Scanner firstNumber=new Scanner(System.in);
    num1=firstNumber.nextInt();
    System.out.print("enter second number:");
    Scanner secondNumber=new Scanner(System.in);
    num2=secondNumber.nextInt();

    System.out.print("enter operator:");
    Scanner inputoOp=new Scanner(System.in);
    ch=inputoOp.next().charAt(0);

    switch (ch) {
        case '+':
            {
                System.out.println("Addition:"+num1+"+"+num2+"="+(num1+num2));
                break;
            }
        case '-' :
            {
                System.out.println("Subtraction:"+num1+"-"+num2+"="+(num1-num2));
                
                break;
            }
            case '*' :
            {
                System.out.println("Multiplication:"+num1+"*"+num2+"="+(num1*num2));
                
                break;
            }
            case '/' :
            {
                System.out.println("Divide:"+num1+"/"+num2+"="+(num1/num2));
                
                break;
            }
            case '%' :
            {
                System.out.println("Modulus:"+num1+"%"+num2+"="+(num1%num2));
                
                break;
            }
        default:
            System.out.println("Please enter a correct value or operator.");
            break;
    }
    firstNumber.close();
    secondNumber.close();
    inputoOp.close();
    }
}
