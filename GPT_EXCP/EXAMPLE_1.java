package GPT_EXCP;
import java.util.InputMismatchException;
import java.util.Scanner;
public class EXAMPLE_1
{
    public static void main(String args [])
    {
        try
        {
            float quotient;
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter the value 1");
            float v1 = obj.nextInt();
            System.out.println("Enter the value 2");
            float v2 = obj.nextInt();
            quotient = v1/v2 ;
            System.out.println("The Division of two numbers is:"+quotient);

        }
        catch (InputMismatchException ime)
        {
            ime.printStackTrace( );
           // System.out.println("Invalid input ! please enter integers only");

        }
        catch(ArithmeticException ae)
        {
            System.out.println("Cannot divide by zero");
        }
        finally
        {
            System.out.println("finally program is ended");
        }


    }
}
