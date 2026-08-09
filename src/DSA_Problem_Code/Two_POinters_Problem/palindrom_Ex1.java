package DSA_Problem_Code.Two_POinters_Problem;



public class palindrom_Ex1 {

    //1. Check String Palindrome
    public static boolean isPalindrome(String str) {

        int left = 0;
        int right = str.length()-1;

        while(left<right){

            if (str.charAt(left)!= str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
return true;

    }

    static void main(String[] args) {
        System.out.println(isPalindrome("carracer"));
        System.out.println(isPalindrome("madam"));
    }
}