package DSA_Problem_Code;

public class Example1 {

    // Print Natural (N) number;
    public static void printNum(int n){
        if (n == 1){
            return;
        }
        System.out.println(n);
        printNum(n-1);
    }

    static void main(String[] args) {
        int n = 7;
        printNum(n);
    }
}
