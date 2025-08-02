package EXCEPTION_HANDLING;

public class MainClass
{
    public static void main(String args [])
    {

//        try {
//            int result = 5/0;
//            System.out.println(a[8]);
//
//        }
//        catch(ArrayIndexOutOfBoundsException e)
//        {
//            System.out.println("Tried to access the out of bound elements");
//        }
//        catch(ArithmeticException e)
//        {
//            System.out.println(e.getStackTrace());
//            System.out.println(e.getMessage());
//            System.out.println(e);
//        }

        int a[] = new int [5];

        System.out.println("Hello Guys");
        try {
            int result = 5/0;
            System.out.println(a[8]);

        }
//        catch(ArrayIndexOutOfBoundsException | ArithmeticException | NullPointerException e)
//         {
//            System.out.println("Handling the exception");
//        }
//        catch(ArithmeticException e)
//        {
//         System.out.println("Handling the exception");
//        }
        catch(Exception e)
        {
            System.out.println("all exception handled");
        }

        System.out.println("Bye Guys");

    }
}
