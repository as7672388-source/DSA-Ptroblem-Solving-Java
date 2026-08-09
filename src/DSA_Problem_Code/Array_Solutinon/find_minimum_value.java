package DSA_Problem_Code.Array_Solutinon;

public class find_minimum_value {
    public static int findMinVal(int []arr){

        int min  = arr[0];

        for (int i = 1; i< arr.length;i++){
            if (arr[i]<min){
                min = arr[i];
            }
        }
        return min;
    }

    static void main(String[] args) {
        int []A = {12,343,213412,312,312,31,2321,12};
        System.out.println(findMinVal(A));
    }
}
