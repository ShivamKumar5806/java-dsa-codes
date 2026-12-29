// search in shorted matrix.

public class searching2D {

    public static boolean searchKeyIndex(int matrix[][],int key){
    
    
    //     int row = 0;
    //     int col = matrix[0].length-1;
    //     while(row < matrix.length && col>=0){
    //         if(matrix[row][col] == key){
    //             System.out.println("key found at ("+row+","+col+")");
    //             return true;            
    //         }
    //         else if(key < matrix[row][col]){
    //             col--;
    //         }
    //         else if(key > matrix[row][col]){
    //             row++;
    //         }
    //     }
    //     System.out.println("key not found");
    //     return false;
    // }


    // 2nd method
        int row = matrix[0].length-1; 
        int col = 0;
        while(row >=0 && col <matrix.length){
            if(matrix[row][col]==key){
                System.out.println("key found at ("+row+","+col+")");
                return true;
            }
            else if(matrix[row][col] > key){
                row--;
            }
            else if(matrix[row][col]<key){
                col++;
            }
        }
        System.out.println("key not found");
        return false;
    }


    public static void main(String[] args) {
        int matrix[][] = {{10,20,30,40},
                          {15,25,35,45},
                          {27,29,37,48},
                          {32,33,39,50}};
        int key =40;
        System.out.println(searchKeyIndex(matrix, key));
    }
}
