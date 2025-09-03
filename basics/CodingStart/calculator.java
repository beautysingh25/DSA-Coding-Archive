import java.util.*;

public class calculator {
    public static void main(String[] args) {
        
        int num1,num2;
    System.out.print("enter first number:");
    Scanner firstNumber=new Scanner(System.in);
    num1=firstNumber.nextInt();
    System.out.print("enter second number:");
    Scanner secondNumber=new Scanner(System.in);
    num2=secondNumber.nextInt();
    System.out.println("Addition:"+num1+"+"+num2+"="+(num1+num2));
    System.out.println("Subtraction:"+num1+"-"+num2+"="+(num1-num2));
    System.out.println("Multiplication:"+num1+"*"+num2+"="+(num1*num2));
    System.out.println("Division:"+num1+"/"+num2+"="+(float)(num1/num2));
    System.out.println("Modulus:"+num1+"%"+num2+"="+(num1%num2));

    

    firstNumber.close();
    secondNumber.close();


    }
}
