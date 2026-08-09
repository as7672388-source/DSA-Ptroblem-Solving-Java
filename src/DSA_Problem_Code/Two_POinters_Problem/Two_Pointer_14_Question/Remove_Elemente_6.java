package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Remove_Elemente_6 {
    public static int removeValueEleM(int []arr, int val){

        int slow = 0;

        for (int fast = 1; fast< arr.length;fast++){

            if (arr[fast] !=val){
                arr[slow] = arr[fast];

                slow++;

            }
        }
        return slow;
    }

    static void main(String[] args) {
        int arr[] ={2,3,4,2,4,3,5,4,6,46,43,24,4,4,};
        int value = 4;

        int size = removeValueEleM(arr,value);
        for (int k = 0; k<size;k++){
            System.out.println(arr[k] + " ");
        }
    }
}
