package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex4_Minimum {

    static void main(String[] args) {
        int []arr = {12,23,43,3,12,34,12,56};
        int min = arr[0];

        for (int num: arr){
            if (min>num){
                min = num;
            }
        }
        System.out.println(min);
    }
}
