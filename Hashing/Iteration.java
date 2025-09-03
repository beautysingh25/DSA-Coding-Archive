import java.util.*;

public class Iteration {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        Set<String> keys = map.keySet();

        map.put("tea", 10);
        map.put("coffee", 20);
        map.put("Pizza", 150);
        map.put("sandwitch", 70);

        // it will give total pairs of set

        // System.out.println(map.entrySet());
        
        // Iteration
        for (String k : keys) {
            System.out.println("key= " + k + " , " + "value= " + map.get(k));
        }
    }
}
