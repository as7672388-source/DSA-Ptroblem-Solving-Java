package DSA_Problem_Code.DSA_Most_Important.For_Each_Loop;

public class Ex7_Search_Element {
    static void main(String[] args) {
        int []arr = {12,32,43,5,32,1,334,32,23};
        int target = 5;
        boolean found = false;
        for (int valve:arr){
            if (target==valve){
                found  = true;
                break;
            }
        }
        System.out.println(found);
    }
}
