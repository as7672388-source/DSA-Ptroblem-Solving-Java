package DSA_Problem_Code.Array_Solutinon;

public class Reverse_array {
    public static void reverseArray(int[]arr){
        // basic for
      for (int i = 0; i<arr.length/2;i++){
          int temp = arr[i];
          arr[i] = arr[arr.length-i-1];
          arr[arr.length-i-1] =temp;

      }
    }
}
