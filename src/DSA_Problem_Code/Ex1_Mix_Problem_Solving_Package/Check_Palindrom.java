package DSA_Problem_Code.Ex1_Mix_Problem_Solving_Package;

public class Check_Palindrom {
    static boolean isPalindrome(int num){
      int x  = num;
      int mod = 0;
      while (num>0){
          int mad=num%10;
          mod = mod*10+mad;
          num = num/10;
      }
      return x==mod;
    }
    static boolean checkPalindromeIsAnPali(int []num , int n){
        for (int i = 0;i<n;i++){
            int ele = num[i];
            if (!isPalindrome(ele)){
                return false;
            }
        }
        return true;
    }

    static void main(String[] args) {
        int []arr ={121,232,6666,24342};
        boolean ans = checkPalindromeIsAnPali(arr,arr.length);
        System.out.println(ans);
    }
}

