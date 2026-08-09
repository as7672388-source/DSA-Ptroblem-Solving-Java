package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex2_Sum_of_Array {

    static void main(String[] args) {
        int []arr = {12,34,32,3,5,42,345};
        int sum = 0;
        for (int num : arr){
            sum += num;
          //  System.out.println(sum);   add sum like palindrome;
        }
        System.out.println(sum);
    }
}
