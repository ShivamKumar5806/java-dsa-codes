public class set_ithBit {
    public static int setBit(int num,int i){
        int bitMask = 1<<i;
        return num|bitMask;
    }
    public static void main(String[] args) {
        System.out.println(setBit(8, 2));
    }
}
