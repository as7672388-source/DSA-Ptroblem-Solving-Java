package DSA_Problem_Code.Array_2D_Solution;

public class EX_Transpose {
    static void main(String[] args) {
//        int [][]arrMatrx = {
//                {1,2,3,},
//                {4,5,6},
//                {7,8,9}};

//        int matrxTransRow = arrMatrx.length;
//        int matrxTransCons = arrMatrx[0].length;
//
//        int [][] transpose = new int[matrxTransRow][matrxTransCons];
//        //transpose
//        for (int i = 0; i<matrxTransRow;i++){
//            for (int j = 0;j<matrxTransCons;j++){
//                transpose[i][j] = arrMatrx[j][i];
//
//            }
//        }
//        //  Print TransPose
//        System.out.printf("print result");
//
//        for (int i = 0;i<matrxTransRow;i++){
//            for (int j = 0; j<matrxTransCons;j++){
//                System.out.printf(" "+transpose[i][j]);
//            }
//            System.out.println();
//        }
        //transpose

        int [][]arrMatrx = {
                {1,2,3,},
                {4,5,6},
                {7,8,9}};

        int matrixTransRow = arrMatrx.length;
        int matrixTransColum = arrMatrx[0].length;

        // create constructor
        int [][] transP  = new int[matrixTransRow][matrixTransColum];

        for(int i =0;i<matrixTransRow;i++){
            for (int j =  0;j<matrixTransColum;j++){
                transP[j][i] = arrMatrx[i][j];
            }
        }

        // Print TransPose
        System.out.printf("TransPose =  ");

        for (int i = 0;i<matrixTransRow;i++){
            for (int j = 0;j<matrixTransColum;j++){
                System.out.print(" "+transP[i][j]);
            }
            System.out.println();
        }


    }
}
