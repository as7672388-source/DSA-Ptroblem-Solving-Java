package DSA_Problem_Code.Array_Solutinon;

public class practiceTest {
//
//1️⃣2️⃣ Similar Questions
//Move Zeroes ⭐⭐
//Remove Duplicates from Sorted Array ⭐⭐
//Partition Array
//Sort Colors ⭐⭐⭐

    /// / Rotate array  = 56781234;
public static void reverArray(int []arr, int left ,int right ){

    while (left<right){

        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;

        left++;
        right--;
    }
}
public static void rotateArray(int[] array,int k){
    int n = array.length;
    k = k%n;

    reverArray(array,0,n-1);
    reverArray(array,0,k-1);
    reverArray(array,k,n-1);


}

    static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8};
        rotateArray(arr,4);

        for (int num : arr){
            System.out.println(num);
        }
    }
}
