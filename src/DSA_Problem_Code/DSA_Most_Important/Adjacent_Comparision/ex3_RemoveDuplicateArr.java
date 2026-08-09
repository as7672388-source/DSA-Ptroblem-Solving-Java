package DSA_Problem_Code.DSA_Most_Important.Adjacent_Comparision;

public class ex3_RemoveDuplicateArr {
    public static int removeDuplicate(int[] arr) {
        if (arr.length == 0) {
            return 0;
        }
        int slow = 0;
        for (int fast = 0; fast < arr.length-1; fast++) {
            if (arr[slow] != arr[fast + 1]) {
                slow++;
                arr[slow] = arr[fast];
            }
        }
        return slow+1;

    }

    static void main(String[] args) {
        int []arr = {12,32,32,43,43,6,54};
        System.out.println(removeDuplicate(arr));
    }
}