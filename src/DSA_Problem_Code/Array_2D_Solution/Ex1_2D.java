package DSA_Problem_Code.Array_2D_Solution;

public class Ex1_2D {
//Matrix addition.
static void main(String[] args) {
    int [][]arrA = {{1,2,3},{4,5,6},{7,8,9}};

    int [][]arrB = {{9,8,7},{6,5,4},{3,2,1}};

    int rows = arrA.length;
    int cols = arrB[0].length;

    int[][] result = new int[rows][cols];
    // matrix Addition
    for (int i = 0;i<rows;i++){
        for (int j = 0;j<cols;j++){
            result[i][j] = arrA[i][j]+arrB[i][j];
        }
    }
    System.out.println("Result Matrix");

    // Print Result
    for (int i = 0; i<rows;i++){
        for (int j = 0;j<cols;j++){
            System.out.print(result[i][j]+ " ");
        }
        System.out.println();
    }
}

}
