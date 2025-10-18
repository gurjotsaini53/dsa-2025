package mathematics;

public class TrailingZerosOfFactorial
{

    public static int naiveSolution(int n)
    {

        int fact  = 1 , result = 0;
        for(int i=1;i<=n;i++)
        {
            fact *=i ;
        }

        while(fact % 10 ==0)
        {
            result++;
            fact /= 10;
        }

        return result;
    }



    public static int efficientSolution(int n)
    {
        int ans = 0 ;

        for(int i=5;n/i>=1;i*=5)
        {
            ans += n/i;
        }

        return ans;
    }

    public static void main(String[] args) {

        int n = 5 ;

        System.out.println(naiveSolution(n));
        System.out.println(efficientSolution(n));
    }
}
