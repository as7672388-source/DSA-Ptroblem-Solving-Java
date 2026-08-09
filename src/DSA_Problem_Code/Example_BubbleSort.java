package DSA_Problem_Code;

public class Example_BubbleSort {

//    static void main(String[] args) {
//        int arr[] = {4,5,3,7,4,2};
//        for (int i = 0; i< arr.length-1;i++) {
//            for (int j = 0; j < arr.length - 1 - i; j++) {
//                if (arr[j] > arr[j + 1]) {                //j is Iterate element
//                    int temp = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = temp;
//                }
//            }
//        }
//            for (int num : arr){
//                System.out.print(num);
//        }
//    }
    // Arr = [12,2,34,16,8,6]
    // bubble sort is sorting method pickup first index and itrete all element and swap with small elements;
    // 12[0] -> sort = [2,12]  : 12<34 no swap ,now itreater value is i[34] -> [2,12,16,8,6,34] => again st 1Positon i[2]-> [2,12,8,6,16,34]
    //               ...... final -> [2,6,8,12,16,34]
    //Space Complexity: O(1)                          / PseudoCode
    //Advantages:                                     /  for i = 0 to n-1
    //Easy to understand and implement.                /  for j = 0 to n-i-2
    //Works in-place (no extra memory needed).          /       if arr[j] > arr[j+1]
    //Disadvantages:                                     /    swap(arr[j], arr[j+1])
    //Inefficient for large datasets compared to algorithms like Merge Sort or Quick Sort.

    static void main(String[] args) {
        int arr[] = {12,4,45,6,7,9,5};
        int n = arr.length;
        for (int i = 0;i<n-1;i++)
        {
            for (int j = 0; j<n-1-i;j++)
            {
                if (arr[j] > arr[j+1]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;

            }
        }

        }
           for (int num : arr){
        System.out.println(num);
    }}
}
