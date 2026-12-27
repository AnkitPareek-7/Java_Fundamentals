/*
 ============================================================================
  Topic: Two-Dimensional and Jagged Arrays in Java
 ============================================================================

 What is a 2D Array?
 - In Java, a multi-dimensional array is an "array of arrays".
 - Conceptually viewed as a table / grid with rows and columns.
 
 Jagged (Ragged) Arrays:
 - Since multi-dimensional arrays are arrays of arrays, each row can have a 
   DIFFERENT number of columns.
 - Saves memory when data per row is uneven.
*/

import java.util.Arrays;

public class TwoDimensionalArray {

    public static void main(String[] args) {

        System.out.println("========== 1. STANDARD 2D ARRAY (MATRIX) ==========");
        // Syntax: dataType[][] arrayName = new dataType[rows][columns];
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Number of rows   : " + matrix.length);
        System.out.println("Number of columns: " + matrix[0].length);

        // Traversing 2D array using nested loops
        System.out.println("\nMatrix Representation:");
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                System.out.print(matrix[row][col] + "\t");
            }
            System.out.println(); // Newline after each row
        }

        // Calculating Principal Diagonal Sum (matrix[i][i])
        int diagonalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            diagonalSum += matrix[i][i]; // 1 + 5 + 9
        }
        System.out.println("\nPrincipal Diagonal Sum (1 + 5 + 9) = " + diagonalSum);


        System.out.println("\n========== 2. JAGGED / RAGGED ARRAY ==========");
        // Row 0 has 2 columns, Row 1 has 4 columns, Row 2 has 3 columns
        int[][] jaggedArray = new int[3][];
        jaggedArray[0] = new int[]{10, 20};
        jaggedArray[1] = new int[]{30, 40, 50, 60};
        jaggedArray[2] = new int[]{70, 80, 90};

        System.out.println("Jagged Array Structure:");
        for (int r = 0; r < jaggedArray.length; r++) {
            System.out.print("Row " + r + " (Length " + jaggedArray[r].length + "): ");
            for (int c = 0; c < jaggedArray[r].length; c++) {
                System.out.print(jaggedArray[r][c] + " ");
            }
            System.out.println();
        }

        // Arrays.deepToString() for printing multi-dimensional arrays easily:
        System.out.println("\nArrays.deepToString(jaggedArray): " + Arrays.deepToString(jaggedArray));
    }
}

/*
Output :

========== 1. STANDARD 2D ARRAY (MATRIX) ==========
Number of rows   : 3
Number of columns: 3

Matrix Representation:
1	2	3	
4	5	6	
7	8	9	

Principal Diagonal Sum (1 + 5 + 9) = 15

========== 2. JAGGED / RAGGED ARRAY ==========
Jagged Array Structure:
Row 0 (Length 2): 10 20 
Row 1 (Length 4): 30 40 50 60 
Row 2 (Length 3): 70 80 90 

Arrays.deepToString(jaggedArray): [[10, 20], [30, 40, 50, 60], [70, 80, 90]]
*/
