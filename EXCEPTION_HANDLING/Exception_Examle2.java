package EXCEPTION_HANDLING;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Exception_Examle2  extends Exception
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        try
        {
            int Sum;
            // int a = 10+20;
            //System.out.println("the value of int  is "+a);
            System.out.println("Enter the value of a");
            int a = obj.nextInt();
            System.out.println("Enter the value of b");
            int b= obj.nextInt();
            Sum = a+b;
            System.out.println("Sum:" +Sum);
        }
        catch (InputMismatchException ime)
        {
            System.out.println("ADD ONLY INTEGER VALUE NOT A FLOAT");

        }
//        finally
//        {
//            System.out.println("FINAL BLOCK IS AUTOMATICALLY EXECUTED");
//
//        }

    }
}
