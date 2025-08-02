package EXCEPTION_HANDLING;
import java.util.*;
public class CustomException
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter age");
        try {
            int age = obj.nextInt();
            if (age > 100) {
                //throw new MyException();
              //  throw new ArithematicException();
            }
        }
        catch (InputMismatchException ime)
        {
            System.out.println(ime);
        }

    }
}
