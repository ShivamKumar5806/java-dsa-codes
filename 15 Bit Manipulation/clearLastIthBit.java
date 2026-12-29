public class clearLastIthBit {
    public static int lastIthBit(int n, int i){
        int bitmast = ~0<<i;
        return n & bitmast;
    }
    public static void main(String[] args) {
        System.out.println(lastIthBit(15, 2));
    }
}
