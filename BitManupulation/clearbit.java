public class clearbit {
    public static int clearBit(int n, int i) {
        int bitmask = ~(1<<i);
        return bitmask & n;
    }
   public static void main(String[] args) {
    System.out.println(clearBit(10, 2));
    System.out.println(clearBit(8, 2));
   } 
}