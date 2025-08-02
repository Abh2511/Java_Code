package JAVA_LINKEDEN_PRACTICE;
import java.util.*;
public class PrimeNumber
{
    public static void main(String[] args)
    {

        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a Number = ");
        int number = obj.nextInt();
        if(isPrime(number))
        {
            System.out.println(number+ " is a prime number");
        }
        else
        {
            System.out.println(number+ "is not a prime number");
        }
    }
   public static boolean isPrime(int num)
    {
        for(int i=2;i<=num/2;i++)
        {
            if(num % i == 0)
            {
                return false;
            }
        }
        return true;
    }
}
