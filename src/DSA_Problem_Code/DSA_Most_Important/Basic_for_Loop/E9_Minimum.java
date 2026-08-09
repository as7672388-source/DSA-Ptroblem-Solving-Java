package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E9_Minimum {
    static void main(String[] args) {
        int arr[] = {23,43,2,34,54,43,46,32,32};
        int min = arr[0];
        for (int num:arr){
            if (num<min){
                min =num;
                System.out.println(min);
            }
        }
    }
}
