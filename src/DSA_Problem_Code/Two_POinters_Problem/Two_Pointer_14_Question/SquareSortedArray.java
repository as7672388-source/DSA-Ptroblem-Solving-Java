package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class SquareSortedArray {

    public static int[] sortedSquares(int[] arr) {

        int n = arr.length;
        int[] result = new int[n];

        int left = 0;
        int right = n - 1;
        int index = n - 1;

        while (left <= right) {

            if (Math.abs(arr[left]) > Math.abs(arr[right])) {

                result[index] = arr[left] * arr[left];
                left++;

            } else {

                result[index] = arr[right] * arr[right];
                right--;
            }

            index--;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {-4,-1,0,3,10};

        int[] ans = sortedSquares(arr);

        for (int num : ans) {
            System.out.print(num + " ");
        }
    }
}