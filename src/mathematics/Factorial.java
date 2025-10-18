package mathematics;

public class Factorial {

    // iterative Apporach
    public static int factorial(int n) {
        if (n==0 || n==1) return 1;
        int result = 1;
        for (int i = 1; i <= n; i++) {
            result *= i;
        }
        return result;
    }

    // recursive approach
    public static int factorialRecursive(int n)
    {
        if (n==0 || n==1) return 1;
        return n * factorialRecursive(n-1);
    }
    public static void main(String[] args) {

        int n = 5 ;
        System.out.println(factorial(n));
        System.out.println(factorialRecursive(n));
    }
}
