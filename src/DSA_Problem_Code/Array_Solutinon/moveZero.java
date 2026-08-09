package DSA_Problem_Code.Array_Solutinon;

public class moveZero {

    public static void moveZeros(int []arr){

        int slow = 0;

        for (int fast = 0;fast< arr.length;fast++){
            if (arr[fast] !=0){

                int temp =arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;

                slow++;
            }
        }

    }

    static void main(String[] args) {
        int arr[] = {12,56,0,67,0,65,0,6,0,654,0};

        moveZeros(arr);
     for(int num : arr){
         System.out.println(num);

     }
    }
}
