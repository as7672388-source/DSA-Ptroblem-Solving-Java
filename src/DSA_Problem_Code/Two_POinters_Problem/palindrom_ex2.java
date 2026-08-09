package DSA_Problem_Code.Two_POinters_Problem;

public class palindrom_ex2 {

    //2. Number Palindrome
    public static boolean isPalindrome(int num){
        int original = num;
        int reverse = 0;

        while (0<num){

            int digit = num %10;
            reverse = reverse*10+digit;
            num = num/10;

        }
        return original==reverse;

    }

    static void main(String[] args) {
        System.out.println(isPalindrome(121));
        System.out.println(isPalindrome(314));
    }
}
