import java.util.HashMap;

public class putOper {
    public static void main(String[] args) {
        // Create 
        HashMap<String, Integer> map = new HashMap<>();

        // Insert - put operation - O(1)
        map.put("tea", 10);
        map.put("pizza", 150);
        map.put("coffee", 20);
        System.out.println(map);

        // get operation - get the value of the key - O(1)
        int price = map.get("pizza");
        System.out.println(price);

        // containsKey operation - check if the key is present return true else false - O(1)
        boolean key = map.containsKey("juice");
        System.out.println(key);

        // Revove operation - remove the key and value - O(1)
        map.remove("tea");
        System.out.println(map);

        // size operation - return the size of the map 
        System.out.println(map.size());

        // clear operation - remove all the key and value 
        map.clear();
        System.out.println(map);

        // isEmpty operation - check if the map is empty return true else false
        System.out.println(map.isEmpty());
    }
    
}