package DSA_Problem_Code;

public class Example_SelectionSort {

    static void main(String[] args) {
        int arr[] = {4,7,8,6,9,1};
        int n = arr.length;
        for (int i = 0; i<n-1; i++)
        {
           int minIndex = i;

            for (int j = i + 1;j<n; j++){
                if (arr[j]<arr[minIndex]){
                    minIndex = j;

                }
            }
            // Swap
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
        for (int num: arr){
            System.out.println(num);
        }
    }
}
