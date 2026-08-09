package DSA_Problem_Code.Two_POinters_Problem;

public class RemoveDuplicate {

    // removeDuplicate using while loop;
    public static int removeDuplicates(int []arr) {


        // LeetCode using removeDuplicate sortedArr;
//        if (arr.length ==0) {
//            return 0;
//        }
//        int i =0;
//
//        for (int j = 1; j<arr.length-1;j++){
//            if (arr[i] != arr[j]){
//                i++;
//                arr[i] =arr[j];
//            }
//        }
//        return i+1;
//
//    }
//
//    static void main(String[] args) {
//        int []arr = {1,2,2,3,4,4,5,6,6,7,7,8,8};
//
//        int length    =removeDuplicates(arr);
//        System.out.println(length);
//
//        for (int k =0; k<length;k++){     // using to store element;
//            System.out.println(arr[k]+" ");
//        }
//    }

  if (arr.length==0){
      return 0;
  }
        int i =0;
        int j = 1;

        while (arr[i]<arr[j])
        {
            if (arr[i]!= arr[j]){
                i++;
                arr[i] = arr[j];

            }
            j++;
        }
        return i+1;
    }

    static void main(String[] args) {
        int []arr = {1,1,2,2,3,3,4,4};
        int length = removeDuplicates(arr);
        System.out.println(length);

        for (int k =0;k<length;k++){
            System.out.println(arr[k] +" ");
        }
    }
}
