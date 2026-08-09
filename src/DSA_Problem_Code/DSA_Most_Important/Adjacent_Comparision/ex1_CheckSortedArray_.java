package DSA_Problem_Code.DSA_Most_Important.Adjacent_Comparision;

public class ex1_CheckSortedArray_ {

    public static boolean checkSortedArr(int []arr){
        for (int i = 0;i< arr.length;i++){
            if (arr[i] >arr[i+1]){
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        int arr[] = {12,332,423,43,43324,23,3234,2332,23};
        System.out.println(checkSortedArr(arr));
    }
}
