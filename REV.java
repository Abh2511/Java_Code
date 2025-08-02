import java.util.Scanner;
public class REV
{
    public static void main(String args [] )
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the value = ");
        int n = obj.nextInt();
        int rev = 0;
        while(n>0)
        {
            int k = n%10;
            rev = (rev*10)+k;
            n = n/10;
        }
        System.out.println("Reverse = "+rev);
    }

}
