public class updatebit {
    public static int setBit(int n,int i){
        int bitmask = 1<<i;
            return n | bitmask;
    }
    public static int clearBit(int n,int i){
        int bitmask = ~(1<<i);
            return n & bitmask;
    }
    public static int updateIthBit(int n,int i,int newBit){
        if (newBit==1) {
            return setBit(n,i);
        }else{
            return clearBit(n,1);
        }

        // n=clearBit(n, i);
        // int bitmask = newBit<<i;
        // return n|bitmask;
    }
    public static void main(String[] args) {
        System.out.println(updateIthBit(10, 0, 1));
        // System.out.println(3>>1);  
    }
}