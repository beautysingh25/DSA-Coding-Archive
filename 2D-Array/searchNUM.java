import java.util.Scanner;

public class searchNUM {
    public static boolean searchNum(int matrix[][], int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length; j++){
                if (matrix[i][j]==key) {
                    System.out.println("\nI found it in  index: ("+i+","+j+")");
                    return true;
                }     
            }  
            System.out.println();           
        }
        System.out.println("Not found"); 
        return false;
    }
    public static void main(String args[]){
        int matrix[][]=new int [3][3];
        System.out.println("Input the value.");
        Scanner sc=new Scanner(System.in);
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        searchNum(matrix, 8);
        sc.close();
    }
}
