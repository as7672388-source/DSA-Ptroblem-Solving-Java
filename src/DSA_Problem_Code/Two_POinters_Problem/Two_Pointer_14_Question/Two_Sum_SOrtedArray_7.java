package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Two_Sum_SOrtedArray_7 {

    public static int[] twoSum(int []arr,int target){
        int left = 0;
        int right  = arr.length-1;

        while (left<right){
            int sum = arr[left] + arr[right];
            if (sum == target){
                return new int[]{left,right};

            } else if (sum<target) {
                left++;
            }
            else {
                right--;
            }

        }
        return new int[]{-1,-1};
    }

    static void main(String[] args) {
        int arr[] = {2,7,13,17};
        int []ans = twoSum(arr,9);

        System.out.println(ans[0]+ " "+ans[1]);
    }
}
