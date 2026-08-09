package DSA_Problem_Code.Two_POinters_Problem.Two_Pointer_14_Question;

public class Check_Palindrome_3 {
    public static boolean checkPalin(String str){

        int left = 0;
        int right = str.length()-1;

        while (left<right){
            if (str.charAt(left)!= str.charAt(right)){
                return false;
            }
            left++;
            right--;

        }
        return true;

    }

    static void main(String[] args) {
        String str  = "BahagvanDas";
        String str2  = "racecar";
        String str3  = "madam";
        System.out.println(checkPalin(str));
        System.out.println(checkPalin(str2));
        System.out.println(checkPalin(str3));
    }
}
