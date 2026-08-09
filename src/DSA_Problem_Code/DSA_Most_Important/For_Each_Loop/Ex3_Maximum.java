package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex3_Maximum {
    static void main(String[] args) {
        int []arr = {12,23,4,12,34,4,23,45,12};
        int max = arr[0];

        for (int num: arr){
            if (max<num){
                max = num;
            }
          //  System.out.println(max); I don't know;
        }
        System.out.println(max);
    }
}
