public class spiral_matrix {

    public static void printSpiral(int[][] matrix) {
        int strCol = 0;
        int endCol = matrix[0].length - 1;
        int strRow = 0;
        int endRow = matrix.length - 1;

        while (strCol <= endCol && strRow <= endRow) {
            // top
            for (int j = strCol; j <= endCol; j++) {
                System.out.print(matrix[strRow][j] + " ");
            }

            // right
            for (int i = strRow + 1; i <= endRow; i++) {
                System.out.print(matrix[i][endCol] + " ");
            }

            // bottom  
            if (strRow < endRow) {
                for (int j = endCol - 1; j >= strCol; j--) {
                    System.out.print(matrix[endRow][j] + " ");
                }
            }

            // left
            if (strCol < endCol) {
                for (int i = endRow - 1; i > strRow; i--) {
                    System.out.print(matrix[i][strCol] + " ");
                }
            }

            strCol++;
            strRow++;
            endCol--;
            endRow--;
        }

        System.out.println(); // Move to next line after printing
    }

    public static void main(String[] args) {
        int matrix[][] = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9,10,11,12},
            {13,14,15,16}
        };
        printSpiral(matrix);
    }
}
