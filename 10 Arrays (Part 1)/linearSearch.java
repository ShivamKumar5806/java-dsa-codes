public class linearSearch {

    // 1st method( without using function)
    // public static void main(String[] args) {
    //     int numbers[] = {3,4,5,6,7,8,9};
    //     int key=6;
    //     for(int i=0;i<numbers.length;i++){
    //         if(numbers[i]== key){
    //             System.out.println("key 6 at index :"+i);
    //             break;
    //         }
    //     }
    // }

    // 2nd method (using function)
    public static void search(int numbers[], int key){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                System.out.println("key 6 at index :"+i);
            }
            
        }
    }
    public static void main(String[] args) {
        int numbers[] = {3,4,5,6,7,8,9};
        int key=6;
        search(numbers, key);
    }
}