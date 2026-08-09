package DSA_Problem_Code.DSA_Most_Important.Adjacent_Comparision;

public class ex4_CountUniqueElement {
    public static int countUniqueEle(int []arr){
        if (arr.length == 0){
            return 0;
        }
        int count = 0;
        for (int fast = 0;fast< arr.length-1;fast++){
            if (arr[count]!=arr[fast]){
                count++;
                arr[count] = arr[fast];
            }
        }
        return count+1;
    }

    static void main(String[] args) {
        int []arr = {12,3,23,2,2,32,21,21};
        int count = countUniqueEle(arr);
        System.out.println("  "  + count);
    }
}
