package mathematics;

public class countDigit {

    public static int count(int n )
    {
        int c = 0 , temp = n ;

        while(temp>0)
        {
            c++;
            temp/=10;
        }
        return c;
    }

    public static void main(String[] args) {
        int n = 1;

        System.out.println(count(n));
    }
}
