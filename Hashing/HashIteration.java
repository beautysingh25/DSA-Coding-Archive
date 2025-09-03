import java.util.HashSet;
// import java.util.Iterator;

public class HashIteration {
    public static void main(String[] args) {
        HashSet<String> hs = new HashSet<>();

        hs.add("india");
        hs.add("kuwait");
        hs.add("pakistan");
        hs.add("us");
        hs.add("china");

        //    Iterator it = hs.iterator();
        //     while (it.hasNext()) {
        //         System.out.println(it.next());
        //     }


        for(String s : hs){
            System.out.println(s);
        }
    }
}
