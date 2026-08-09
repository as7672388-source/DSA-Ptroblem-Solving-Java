package DSA_Problem_Code.Two_POinters_Problem.PractisSection;

public class remoDuplicate {

    public static int removeDup(int []arr){
        if (arr.length ==0){
                return 0;}

            int left = 0;
            int right = 1;

            while (arr[right]< arr.length){
                if (arr[left]!= arr[right]){
                    left++;
                    arr[left] = arr[right];


                }
                right++;
            }
         return left+1;

    }

    static void main(String[] args) {
        int arr[] = {1,2,1,2};
        int result = removeDup(arr);

        System.out.println(result);
        for (int k=0 ; k< result;k++){
            System.out.println(arr[k] +  " ");
        }
    }
}
