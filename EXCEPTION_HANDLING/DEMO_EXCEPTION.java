package EXCEPTION_HANDLING;
import java.util.InputMismatchException;
import java.util.Scanner;
public class DEMO_EXCEPTION
{
    public static void main(String args[])
    {
      try
      {
          Scanner obj = new Scanner(System.in);
          System.out.println("Enter the int value");
          int v = obj.nextInt(); // Exception for Non_int value.
          System.out.println("The value v:"+v);

      }// end of try
      catch (InputMismatchException ob)
      {
          System.out.println("Enter only integer value:");

      }
    }
}
