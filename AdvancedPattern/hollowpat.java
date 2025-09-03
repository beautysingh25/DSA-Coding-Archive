// package AdvancedPattern;

class hollowpat {
    public static void hollow_rectangle(int totalRow,int totalCols){
        for (int i = 1; i <=totalRow; i++) {
            for (int j = 1; j<=totalCols ; j++) {
                if (i==1||i==totalRow||j==1||j==totalCols) {
                System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
       hollow_rectangle(3, 4);
    }
    
}