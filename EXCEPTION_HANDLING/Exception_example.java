package EXCEPTION_HANDLING;

import java.util.InputMismatchException;

public class Exception_example
{
    public static void main(String args [])
    {
        try
        {
            int a =10 / 0;
        }
        catch (InputMismatchException ime)
        {
            System.out.println("Can not divided by 0");
        }
        finally
        {
            System.out.println("Finally block is always executed:");
        }
    }
}
