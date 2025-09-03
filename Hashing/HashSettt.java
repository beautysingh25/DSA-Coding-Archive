import java.util.HashSet;

public class HashSettt {
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();


        hs.add(28);
        hs.add(7);
        hs.add(4);
        hs.add(4);
        hs.add(2);

        System.out.println(hs);

        if (hs.contains(7)) {
            System.out.println("7 contains");
        }
        if (hs.contains(28)) {
            System.out.println("yes");
        }else{
            System.out.println("no");
        }

        hs.remove(28);
        System.out.println(hs);

        hs.clear();
        System.out.println(hs.size());
        System.out.println(hs.isEmpty());
    }
}
