package DSA_Problem_Code.Array_2D_Solution;

public class E1_Explain_Nested_2D_Loops {
//    for(int i = 0;i<arr.length;i++){
//        for (int j = 0;j<arr[i].length;j++){
//            System.out.println(arr[i][j]+" ");
//
//        }
//        System.out.println();
   // }

    static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};
        for (int i = 0; i< arr.length;i++){
            for (int j = 0;j<arr[i].length;j++){
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }
    }
}
// Level 2 (Intermediate)
//Matrix addition.
//Matrix subtraction.
//Matrix multiplication.
//Transpose of a matrix.
//Check if a matrix is symmetric.
//Reverse each row.
//Reverse each column.
//Rotate the matrix 90° clockwise.
//Rotate the matrix 90° anti-clockwise.
//Replace all negative numbers with 0.

//  Level 3 (Interview)
//Spiral matrix traversal.
//Wave traversal.
//Zigzag traversal.
//Boundary traversal.
//Print upper triangular matrix.
//Print lower triangular matrix.
//Find the saddle point of a matrix.
//Search in a row-wise and column-wise sorted matrix.
//Hourglass Sum (HackerRank 2D Array - DS).
//Set Matrix Zeroes.
//Level 4 (Frequently Asked in Interviews)
//Rotate Image (LeetCode 48).
//Number of Islands.
//Flood Fill.
//Word Search.
//Sudoku Validator.
//Maximum Area of Island.
//Unique Paths.
//Minimum Path Sum.
//Search a 2D Matrix.
//Search a 2D Matrix II.