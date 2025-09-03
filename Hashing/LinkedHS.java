import java.util.LinkedHashSet;

public class LinkedHS {
    public static void main(String[] args) {
        LinkedHashSet<String> lhs = new LinkedHashSet<>();

        lhs.add("india");
        lhs.add("kuwait");
        lhs.add("pak");
        lhs.add("pak");
        lhs.add("china");

        System.out.println(lhs);
    }
}
