package DSA_Problem_Code.Two_POinters_Problem;

public class DuplicateArr_ex1 {

    //Problem 4: Remove Duplicates from Sorted Array ⭐⭐
    public static int  RemoveDuplicateArr(int []arr){


        // this method leetCode Solution
     if (arr.length==0)
         return 0;
     int i =0;
     for (int j =1; j< arr.length;j++){

         if (arr[i] != arr[j]){
             i++;
         arr[i] = arr[j];
         }
     }
     return i+1;
    }

    static void main(String[] args) {
        int []arr = {1,2,2,3,3,4,4,5,5,8};
        int length =RemoveDuplicateArr(arr);
        System.out.println(length+"unique element");
        for (int k =0; k<length;k++){
            System.out.print(arr[k] + " ");
        }

    }
}
