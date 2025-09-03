// package backtracking;

/* Find & print all subsets of a given string 
    "abc - ab,bc,ac,a,b,c,abc, " " */ 
 

public class subsets {
    public static void sub_sets(String str, String ans, int i) {
        //base case
        if (i == str.length()) {
            if (ans.length() == 0) {
                System.out.println("null");
            }else{
                System.out.println(ans);
            }  
            return;
        }

        //Recursion

        //yes condition
        sub_sets(str, ans+str.charAt(i), i+1);

        //no condition
        sub_sets(str, ans, i+1);
    }
    public static void main(String[] args) {
        String str = "abc";
        sub_sets(str, "", 0);
    }
}
    
