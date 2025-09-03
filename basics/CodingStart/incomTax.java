import java.util.Scanner;

public class incomTax {
    public static void main(String[] args) {

        int tax;
        System.out.print("enter your income:");
        Scanner inputIncome=new Scanner(System.in);
        int income=inputIncome.nextInt();
        if (income<=500000) {
            tax=(int)(income*0);
        }
        else if ((income>500000)&&(income<=1000000)) {
            tax=income*20/100;
        }
        else
            {
                tax=(int)(income*30/100);
            }
        inputIncome.close();
        System.out.println("IncomeTax="+tax);
    }
}