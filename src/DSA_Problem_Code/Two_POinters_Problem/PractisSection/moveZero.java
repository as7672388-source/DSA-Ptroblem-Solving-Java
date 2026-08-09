package DSA_Problem_Code.Two_POinters_Problem.PractisSection;

public class moveZero {

    public static void moveZero(int arr[]) {
        int slow = 0;

        for (int fast = 0; fast < arr.length; fast++) {
            if (arr[fast] != 0) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;

                slow++;

            }
        }
    }
    static void main(String[] args) {
        int arr[]  = {1,2,0,5,9,0,5};

        moveZero(arr);
        System.out.println(arr);
        for (int num : arr){
            System.out.println(num);
        }
    }
}
