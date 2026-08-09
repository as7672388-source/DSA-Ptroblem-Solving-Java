package DSA_Problem_Code.Array_Solutinon;

public class rotateArray {
    public static void rotateArr (int []arr,int left,int right){

        while (left<right){

            int temp = arr[left];
            arr[left] =arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

    }

    public static void rotate(int []arr,int k){
        int n = arr.length;
        k = k % n;
        rotateArr(arr,0,n-1);
        rotateArr(arr,0,k-1);
        rotateArr(arr,k,n-1);
    }
    static void main(String[] args) {
        int arr[] = {1,2,3,4,5,6,7,8,9};

        rotate(arr,4);

        for (int num : arr){
            System.out.println(num+" ");
        }

    }
}
