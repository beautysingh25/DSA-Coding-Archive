/*  Binary String Problem
 *  Print all binary strings of size N without consecutive ones.
 */


public class BinaryString {
    public static void printBinartString(int n,int lastPlace, String str){
        // base case 
        if (n==0) {
            System.out.println(str);
            return;
        }

        printBinartString(n-1, 0, str+"0");

        if (lastPlace == 0) {
            printBinartString(n-1, 1, str+"1");
        }
    }

    public static void main(String[] args) {
        printBinartString(3, 0, "");
    }
}
