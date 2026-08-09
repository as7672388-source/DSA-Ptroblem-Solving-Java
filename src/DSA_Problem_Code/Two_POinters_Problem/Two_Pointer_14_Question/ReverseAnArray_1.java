package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class ReverseAnArray_1 {
    //⭐⭐

    public static void reverseArr(int []arr){

        int left = 0;
        int right = arr.length-1;

        while (left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

        }



    }

    static void main(String[] args) {
        int arr[] = {2,3,45,4,23};
        reverseArr(arr);

        for (int num : arr){
            System.out.print(" "+num);
        }
    }
}
