package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex5_Count_Even {
    static void main(String[] args) {
        int []arr = {1,2,1,2,3,2,1,4,23,3,12,1};
        int count =0;

        for (int value : arr){
            if (value%2==0){
                count++;
            }
        }
        System.out.println(count);
    }
}
