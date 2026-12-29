
public class clearRangeOfIthBit {

    public static int clearRangeofBit(int n, int i, int j) {
        int bitMaskA = (~0) << (j+1);
        int bitMaskB = (1<<i)-i;
        int origBitmask = bitMaskA | bitMaskB;
        return n & origBitmask;
    }

    public static void main(String[] args) {
        System.out.println(clearRangeofBit(10, 2, 4));
    }
}
