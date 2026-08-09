package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class check_palindrome_ExtraPractice {
    public static boolean checkPalindrome(String str){

        int left = 0;
        int right = str.length()-1;

        while (left<right){
            if (str.charAt(left) != str.charAt(right)){
                return false;
            }
            left++;
            right--;

        }
        return true;
    }

    static void main(String[] args) {
        String str = "MadaM";
        String str2 = "racecar";
        String str3 = "hello_jaal";

        System.out.println(checkPalindrome(str));
        System.out.println(checkPalindrome(str2));
        System.out.println(checkPalindrome(str3));

    }
}
