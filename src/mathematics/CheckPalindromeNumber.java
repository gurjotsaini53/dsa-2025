package mathematics;

public class CheckPalindromeNumber {

   public static boolean isPalindrome(int number) {
       boolean flag = false;

       int rev =0, temp = number,rem;

       while(temp>0)
       {

           rem = temp%10;
           rev= rev*10+rem;
           temp=temp/10;
       }

       if(number==rev)
           flag = true;


       return flag;
   }
    public static void main(String[] args) {

        int n = 123;

        System.out.println(isPalindrome(n));
    }
}
