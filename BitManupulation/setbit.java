public class setbit {
    public static int setBit(int n, int i) {
        int bitmask = 1<<i;
        return bitmask | n;
    }
   public static void main(String[] args) {
    System.out.println(setBit(10, 2));
    System.out.println(setBit(8, 2));
    System.out.println(setBit(3, 1));
   }
}
