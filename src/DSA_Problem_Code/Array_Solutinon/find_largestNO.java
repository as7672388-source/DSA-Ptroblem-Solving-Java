package DSA_Problem_Code.Array_Solutinon;

public class find_largestNO {

//    static void main(String[] args) {
//        int[] arr = {1, 2, 45, 5, 678, 45, 345, 657};
//        int max = Integer.MIN_VALUE;
//        for (int i = 0; i < arr.length; i++) ;
//        {
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] > max) {
//                    max = arr[i];
//                }
//            }
//            System.out.println(max);
//
//        }
//
//    }

    public static int firstMax (int []A){

        int max = A[0];

        for (int i = 0; i<A.length; i ++){
            if (A[i] > max){
                max =  A[i];;

            }
        }
        return max;
    }

    static void main(String[] args) {
        int Arr[] = {2113,234,45,5436,345,56,345,324};
        System.out.println(firstMax(Arr));
    }

}
