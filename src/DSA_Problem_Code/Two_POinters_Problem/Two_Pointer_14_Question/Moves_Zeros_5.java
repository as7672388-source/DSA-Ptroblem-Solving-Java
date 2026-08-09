package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Moves_Zeros_5 {

    public static void moveZeroes(int []arr)
    {
        int slow = 0;

        for (int fast = 0;fast<arr.length; fast++){
            if (arr[fast]!=0){
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast]= temp;

                slow++;

            }
        }
    }

    static void main(String[] args) {
        int []arr = {0,1,0,43,32,0};
        moveZeroes(arr);
        System.out.println(arr);
         for (int num : arr){
             System.out.println( num + "");
         }
    }
}
