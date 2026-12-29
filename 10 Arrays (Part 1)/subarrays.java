public class subarrays {
    public static void subarray(int numbers[]) {
        for(int i=0;i<numbers.length;i++){ //for start
            int start=i;
            for(int j=i;j<numbers.length;j++){// for end
                int end=j;
                for(int k=start;k<=end;k++){ // for print
                    System.out.print(numbers[k]+" ");
                }
                System.out.println();
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        subarray(numbers);

    }
}
