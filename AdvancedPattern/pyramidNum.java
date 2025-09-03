// package AdvancedPattern;

public class pyramidNum {
    public static void inverted_roated_half_pyramid_num(int n){
        for (int i = 0; i <=n-1; i++) {
            for (int j = 1; j <=n-i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        inverted_roated_half_pyramid_num(5);
    }
}
