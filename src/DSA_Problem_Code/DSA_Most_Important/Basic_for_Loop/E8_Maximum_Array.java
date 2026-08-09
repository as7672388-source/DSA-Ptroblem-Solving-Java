package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E8_Maximum_Array {

    static void main(String[] args) {
        int []arr  = {12,23,43,32,35,23,43,32,32};
        int max = arr[0];
        int count = 0;
        for (int i =0;i<arr.length;i++){
            if (arr[i] > max || arr[i]!=max){
                max = arr[i];
                count++;
            }
        }
        System.out.println(max+" "+count);
    }
}
