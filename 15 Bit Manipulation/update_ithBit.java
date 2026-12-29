public class update_ithBit {
    public static int clearBit(int n,int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }

    public static int updateBit(int n,int i,int newMask){
        n = clearBit(n,i);
        int bitmask = newMask << i;
        return n | bitmask;
    }

    public static void main(String[] args){
        System.out.println(updateBit(10, 2, 1));
    }
}
