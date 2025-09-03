public class GetIthBit {
    public static int getBit(int n, int i) {
        int bitmask = 1<<i;
        if ((bitmask & n) == 0) {
            return 0;
        }else {
            return 1;
        }
    }
   public static void main(String[] args) {
    System.out.println(getBit(10, 2));
    System.out.println(getBit(1, 2));
    System.out.println(getBit(15, 1));
    System.out.println(getBit(8, 3));
   }
}
