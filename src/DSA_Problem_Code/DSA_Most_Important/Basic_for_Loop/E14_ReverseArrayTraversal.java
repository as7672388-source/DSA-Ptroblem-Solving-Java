package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E14_ReverseArrayTraversal {
    static void main(String[] args) {
        int []arr = {24,32,453,432,32,32,34,43,34,3,3,3,32,323};

        for (int i = arr.length-1;i>=0;i--){
            System.out.print(" "+arr[i]);
        }
    }
}
