package DSA_Problem_Code.Array_2D_Solution;

public class Ex2_2D_Substraction {
    static void main(String[] args) {
        int [][] A = {{21,12,32},{34,345,34},{32,43,345}};
        int [][] B = {{21,12,32},{34,345,34},{32,43,345}};

        int rows  = A.length;
        int cons = B[0].length;

        int res[][] = new int[rows][cons];
        //Addition
        for (int i = 0;i<rows;i++){
            for (int j = 0;j<cons;j++){
                res[i][j] = A[i][j]-B[i][j];

            }
        }
        System.out.println(" Matrix Result");

        for (int i = 0; i<rows;i++){
            for (int j = 0;j<cons;j++){
                System.out.printf(" "+res[i][j]);
            }
            System.out.println();
        }
    }
}
