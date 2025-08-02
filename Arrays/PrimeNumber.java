package Arrays;
import java.util.Scanner;
public class PrimeNumber
{
    public static void main(String[] args)
    {
            Scanner obj = new Scanner(System.in);
            int n;
            //  int i;
            int count = 0; // Division Counter
            System.out.println("Enter a Number");
            n = obj.nextInt();
            for (int i = 1; i<=n; i++)
            {
                if (n % i == 0) {
                    count ++;
                }
                if (count == 2)
                {
                    System.out.println(n+ "Is a Prime Number");

                } else
                {
                    System.out.println(n+ "Is not a Prime Number");
                }
            } // end of for loop

//        catch (ArithmeticException ae)
//        {
//            System.out.println("EXECUTE A  PROGRAM BY ANY ERROR ");
//
//        }

    }
} // END OF CLASS
