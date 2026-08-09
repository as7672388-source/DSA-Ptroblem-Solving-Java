package DSA_Problem_Code.Array_Solutinon;

public class arrayIsSorted {
    public static boolean isSorted(int []arr){

        for (int i = 0;i<arr.length-1;i++){
            if (arr[i] > arr[i+1]){
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        int []arr = {1,2,3,4,5};
        System.out.println(isSorted(arr));
    }
}
