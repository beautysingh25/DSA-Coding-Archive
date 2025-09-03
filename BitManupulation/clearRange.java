 public class clearRange {
    public static int  clearRngBit(int n,int i,int j){
        int a = ((~0)<<(j+1));
        int b = (1<<i)-1;
        int bitmask = a|b;
        return n & bitmask;
    }
    public static void main(String[] args) {
        System.out.println(clearRngBit(15, 1, 3));
    }
}

