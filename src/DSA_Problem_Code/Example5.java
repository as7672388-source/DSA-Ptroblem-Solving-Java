package DSA_Problem_Code;

public class Example5 {
    //  print x^n (Stack height = n)  ;
    public static int xPower(int x , int n){
        if (x == 1){
            return 1;
        }
        if (n == 0){
            return 0;
        }
        int xPow_nm1 = n-1;
        int xPow = x*xPow_nm1;
        System.out.println(xPow);
        return xPow_nm1;
    }

    static void main(String[] args) {
        int x = 2 , n = 5;
        int ans = xPower(x,n);
        System.out.println(ans);
    }
}
