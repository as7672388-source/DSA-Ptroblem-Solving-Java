package DSA_Problem_Code.Two_POinters_Problem;

public class palindrome_Ex4 {

    // 4.4. Ignore Case;

    public static boolean ignorePalindrome(String str){

       // str = str.toLowerCase();
        //5. Ignore Spaces
        str =str.replace(" "," ");
        int left = 0;
        int right = str.length()-1;

        while (left<right)
        {
            if (str.charAt(left)!=str.charAt(right)){
                return false;

            }
            left++;
            right--;
        }
        return true;

    }

    static void main(String[] args) {
        System.out.println(ignorePalindrome("Madam"));
        System.out.println(ignorePalindrome("nurses run"));
    }
}
