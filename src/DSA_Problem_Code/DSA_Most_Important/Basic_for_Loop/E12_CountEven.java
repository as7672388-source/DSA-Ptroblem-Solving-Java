package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E12_CountEven {
    static void main(String[] args) {
        int []arr = {12,32,23,34,23,12,23,12,32,12,32,12,3,1,1};
        int count = 0;
        for (int i = 0;i< arr.length;i++){
            if (arr[i] %2 ==0){
                count++;
            }
        }
        System.out.println(count);

    }
}
