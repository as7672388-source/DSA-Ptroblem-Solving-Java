package DSA_Problem_Code.Ex1_Mix_Problem_Solving_Package;

public class checkPalindrome {
    public static boolean checkPalindrome(String str){
        int left = 0;
        int right = str.length()-1;

        while (left<right){
            if (str.charAt(left) != str.charAt(right))
                {
                    return false;
                }
                left++;
                right--;
            }
        return true;

    }

    static void main(String[] args) {
        String st = "madam";

        System.out.println(checkPalindrome(st));
    }
}
