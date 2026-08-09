package DSA_Problem_Code.Two_POinters_Problem;

import static DSA_Problem_Code.Two_POinters_Problem.RemoveDuplicate.removeDuplicates;

public class duplicateEx2
{
    //  removeDuplicate sorted array  using While;

  public static int removeDupli(int arr[]){

        if (arr.length==0){
            return 0;
        }
        int left =0;
        int right = 1;
while ( right < arr.length) {
    if (arr[left] != arr[right]) {
        left++;
        arr[left] = arr[right];

    }
    right++;
}
    return left+1;

    }

    static void main(String[] args) {
        int []arr = {1,1,2,2,3,3,4,4,5,5,5,6};
        int size = removeDupli(arr);
        System.out.println(size);

        for (int k = 0;k<size;k++){ //  use of this print the uniqe value
            System.out.println(arr[k]+" ");
        }

//       if (arr.length == 0)
//        return 0;
//
//    int slow = 0;
//    int fast = 1;
//
//        while (fast < arr.length) {
//
//    if (arr[slow] != arr[fast]) {
//        slow++;
//        arr[slow] = arr[fast];
//    }
//
//    fast++;
//}
//
//        return slow + 1;
//}
//
//public static void main(String[] args) {
//
//    int[] arr = {1,1,2,2,3,4,4};
//
//    int size = removeDupli(arr);
//
//    for(int i = 0; i < size; i++) {
//        System.out.print(arr[i] + " ");
//    }
}

}
