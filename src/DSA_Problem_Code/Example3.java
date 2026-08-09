package DSA_Problem_Code;

public class Example3 {
    // print factorial of a number  = n;

    public static int calFact(int n){
        if (n ==1 || n==0){
            return 1;
        }
        int calc_nm1 =calFact(n-1);
        int calc_n = n*calc_nm1;
        return calc_n;
    }

    static void main(String[] args) {
        int n = 5;
        int ans = calFact(n);
        System.out.println(ans);
    }
}
