package DSA_Problem_Code.Two_POinters_Problem;

public class palindrome_Ex3 {
    //3. Character Array Palindrome

    public static boolean isPalindrome(char[] arr){

        int left = 0;
        int right = arr.length-1;

        while (left<right){
            if (arr[left]!= arr[right]){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    static void main(String[] args) {
        char []arr = {'a','b','h','a','y'};
        System.out.println(isPalindrome(arr));
    }
}
