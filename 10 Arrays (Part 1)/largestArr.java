public class largestArr {
    public static int getLargest(int marks[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0;i<marks.length;i++){
            if(marks[i]>largest){
                largest = marks[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int marks[] = {4,5,10,7,32,9};
        System.out.println(getLargest(marks));
        
    }
}
