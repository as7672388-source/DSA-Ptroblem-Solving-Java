package DSA_Problem_Code;

public class Example_InsertionSort {
    static void main(String[] args) {
        int arr[] = {9,6,8,4,1,3};
        for (int i = 1;i < arr.length; i++){
            int selectKey = arr[i];
            int j = i-1;

            while (j >= 0 && arr[j] > selectKey)
            {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1]  = selectKey;
        }
        for (int num : arr){
            System.out.println(num);
        }
    }
}
