package DSA_Problem_Code.Array_Solutinon;

public class ReverseArray {

    public static void ReversArray(int []arr){

        //Reverse String
        //Reverse Character Array
        //Reverse Words in a String
        //Rotate Array
        //Palindrome Check
        int left = 0;
        int right = arr.length -1;

        while (left<right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

        }

    }

    static void main(String[] args) {
        int[] arr1 = {12,32,434,5,667,768,65};

       ReversArray(arr1);

      for (int num : arr1){
          System.out.println(num);
      }
    }
}
