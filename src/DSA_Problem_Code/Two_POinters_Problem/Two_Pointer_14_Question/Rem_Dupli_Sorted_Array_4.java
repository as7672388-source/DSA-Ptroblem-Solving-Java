package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Rem_Dupli_Sorted_Array_4 {

    public static int removeDuplicate(int []arr) {

        if (arr.length == 0) {
            return 0;   }

            int left = 0;
            int right = 1;

            while (right < arr.length) {
                if (arr[left] != arr[right]) {
                    left++;
                    arr[left] = arr[right];
                }
                right++;
            }
            return left + 1;
        }
    static void main(String[] args) {
        int arr[] = {1,2,3,4,4,5,5,6,6};
       int size= removeDuplicate(arr);

        for (int k = 0; k<size;k++){
            System.out.println(arr[k] +" ");
        }

    }

}