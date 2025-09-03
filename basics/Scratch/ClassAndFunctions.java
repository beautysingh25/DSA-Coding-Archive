public class ClassAndFunctions {
    public static void main(String[] args) {
        String str = "123";
        String ptr = "456";
        System.out.println(str);
        System.out.println(ptr);
        System.out.println(str + 4); // string m 4 concatinate hogi
        System.out.println(ptr + 4); // string m 4 concatinate hogi


        System.out.println(Integer.parseInt(str)); //convert into int.
        System.out.println(Float.parseFloat(str)); //convert into int.

        System.out.println(Integer.parseInt(str) + 2); // 1st converting into int after adding 2 == 123+2 == 125.
        System.out.println(str+1); // but actual str not changing that's why here again concatinating 1.
        
    }
}
