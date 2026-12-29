// Question 1 : Print the number of 7’s that are in the 2d array.
// Example :
// Input - int[][] array = { {4,7,8},{8,8,7} };
// Output - 2


// public class practice {

// public static int numCount(int matrix[][],int key){
//     int count = 0;
//     for(int i=0;i<matrix.length;i++){
//         for(int j=0;j<matrix[0].length;j++){
//             if(matrix[i][j] == key){
//                 count += 1;
//             }
//         }
//     }
//     return count;
// }

//     public static void main(String[] args) {
//         int[][] matrix = {{4,5,7},
//                           {7,8,9}};
//         int key = 7;
//         System.out.println(numCount(matrix,key));
//     }
// }


// Question 2 : Print out the sum of the numbers in the second row of the “nums” array.
// Example :
// Input - int[][] nums = { {1,4,9},{11,4,3},{2,2,3} };
// Output - 18

// public class practice{

//     public static int printSecRow(int nums[][]){
//         int sum = 0;
//         for(int j=0;j<nums[0].length;j++){
//             sum += nums[1][j];
//         }
//         return sum;
//     }
//     public static void main(String[] args) {
//         int[][] nums = { {1,4,9},
//                          {11,4,3},
//                          {2,2,3} };
//         System.out.println(printSecRow(nums));
//     }
// }

// Question 3 : Write a program to Find Transpose of a Matrix.
// What is Transpose?
// Transpose of a matrix is the process of swapping the rows to columns. For a 2x3 matrix

// public class practice {
//     public static void originalMatrix(int matrix[][]){
//         for(int i=0;i<matrix.length;i++){
//             for(int j=0;j<matrix[0].length;j++){
//                 System.out.print(matrix[i][j]+" ");
//             }
//             System.out.println();
            
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int row = 2, column = 3;
//         int[][] matrix = { {2, 3, 7}, 
//                            {5, 6, 7} };

//         originalMatrix(matrix);

//         int Transpose[][] = new int[column][row];
//         for(int i=0;i<row;i++){
//             for(int j=0;j<column;j++){
//                 Transpose[j][i] = matrix[i][j];
//             }
//         }
//         originalMatrix(Transpose);

//     }
// }