package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex10_Sum_ofList {
    static void main(String[] args) {
        int []arr = {123,324,345,21,313,45,13,345,43};
        int sum =0;
        for (int num : arr){
            sum +=  num;
        }
        System.out.println(sum);
    }
}
