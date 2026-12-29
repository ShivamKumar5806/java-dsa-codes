public class clear_ithBit{
    public static int clearBit(int n,int i){
        int bitMask = ~(1<<i);
        return n & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(clearBit(7, 1));
    }
}


