package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Reverse_a_String_2 {

    public static String reverseString(String str){

        char []arr = str.toCharArray();
        int left = 0;
        int right = arr.length-1;

        while (left<right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;

        }

        return new String(arr);
    }

    static void main(String[] args) {
        String str = "ABHAYSINGH";
        System.out.println(reverseString(str));


    }
}
