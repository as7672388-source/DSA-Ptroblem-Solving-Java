package DSA_Problem_Code.DSA_Most_Important.Adjacent_Comparision;

public class ex2_CountDupliArray {

    public static int countDuplicate(int []arr){
        int count  = 0;

        for (int i = 0;i<arr.length-1;i++){
            if (arr[i] == arr[i+1]){
                count++;
            }
        }
        return count;
    }

    static void main(String[] args) {
        int []arr = {12,12,32};
        System.out.println(countDuplicate(arr));
    }
}
