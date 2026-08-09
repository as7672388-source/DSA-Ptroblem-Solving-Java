package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex6_Count_Odd {
    static void main(String[] args) {
        int []arr = {12,23,12,23,1,43,5,23,345,32,543,32};

        int count =0;
        for (int value : arr){
            if (value %2!=0){
                count++;
            }
        }
        System.out.println("it is Odd value = "+count);
    }
}
