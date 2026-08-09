package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E11_SumOfArray {

    static void main(String[] args) {
        int []arr = {23,34,54,4,54,56,23,23};
         int sum = 0;
         for (int i = 0;i<arr.length;i++){
             sum += arr[i];
         }
        System.out.println(sum);
    }
}
