package DSA_Problem_Code.DSA_Most_Important.Basic_for_Loop;

public class E13_SearchElement {
    static void main(String[] args) {
        int []arr =  { 12,23,2,34,43,23,32,32,32};

        int target = 26;
        boolean found = false;
        for (int i = 0;i<arr.length;i++){
            if (arr[i] == target){
                found= true;
            }
        }
        System.out.println(found);
    }
}
