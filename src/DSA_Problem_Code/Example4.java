package DSA_Problem_Code;

public class Example4 {
    // print the fibonacci till nth term;
    // a , b , c  = 0,1,1,2,3,5,8.....
    public static void fibonacci(int n,int a,int b){
        if (n  == 0){
            return;
        }
        int c = a +b;
        System.out.println(c);
        fibonacci(a,b,n-1);
    }

    static void main(String[] args) {
        int a = 1;
        int b = 2;

        int n = 7;
        System.out.println(a);
        System.out.println(b);
        fibonacci(a,b,n-2);
    }
}
