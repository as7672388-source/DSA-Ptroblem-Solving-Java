package DSA_Problem_Code.Ex1_Mix_Problem_Solving_Package;

public class reversArray {
    public static void reversArray(int []arr,int n){
        int []B = new int[n];
        for (int i = 0; i<n;i++){
            B[i] = arr[n-i-1];

        }
        for (int i =0;i<n;i++){
            arr[i] = B[i];
        }
    }

    static void main(String[] args) {
        int array[] = {23,32,3,34,34,23,43};

       reversArray(array, array.length);

        for (int num : array){
            System.out.print(" "+num);
        }
    }
}
