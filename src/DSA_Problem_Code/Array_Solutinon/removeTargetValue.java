package DSA_Problem_Code.Array_Solutinon;

public class removeTargetValue {

    public static int removeTarget(int[]arr,int value){
        int slow = 0;

        for (int fast = 0;fast<arr.length;fast++) {

            if (arr[fast] != value) {
                arr[slow] = arr[fast];

                slow++;
            }
        }
        return slow;
    }

    static void main(String[] args) {
        int []arr = {12,23,34,34};
        int target = 34;
        int six = removeTarget(arr,target);

        for (int k = 0;k<six;k++){
            System.out.println(arr[k]+ " ");
        }
    }
}
