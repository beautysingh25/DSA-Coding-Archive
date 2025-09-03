import java.util.*;


public class LinkedHashM {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        lhm.put("india" ,  1);
        lhm.put("bhutan", 10);
        lhm.put("china", 100);
        lhm.put("dubai", 104);

        System.out.println(lhm);
    }   
}