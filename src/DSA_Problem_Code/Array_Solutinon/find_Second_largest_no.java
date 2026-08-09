package DSA_Problem_Code.Array_Solutinon;

public class find_Second_largest_no {

//    static void main(String[] args) {
//
//        int []A = {234,234,435,23,4,5,234,235,2,3423,424,32};
//        int first = A[0];
//        int secondMax = Integer.MIN_VALUE;
//
//        for (int i = 0; i < A.length; i++) {
//            if (A[i] > first) {
//                secondMax = first;
//                first = A[i];
//
//            } else if (A[i] > secondMax) {
//                secondMax = A[i];
//            }
//        }
//        System.out.println(secondMax);
//    }

    public static int findSecondLargest(int []Arr){

        int firstVal = Arr[0];
        int SecondVal = Integer.MIN_VALUE;

        for (int i = 1; i<Arr.length;i++){
            if (Arr[i]>firstVal){
                SecondVal = firstVal;
                firstVal = Arr[i];

            } else if (Arr[i] > SecondVal && Arr[i]>firstVal) {

                SecondVal = Arr[i];


            }
        }
        return SecondVal;
    }

    static void main(String[] args) {
        int arr[] = {23,23,4,245,234,32,43,24,453,23,32};
        System.out.println(findSecondLargest(arr));
    }
}
