//package EXCEPTION_HANDLING;
//import java.util.InputMismatchException;
//import java.util.Scanner;
//public class Demo_Exception2 extends Exception
//{
//    Demo_Exception2(String msg)
//    {
//        super(msg);
//    }
//    public static void main(String args[])
//    {
//        Scanner obj = new Scanner(System.in);
//        try
//        {
//            obj = new Scanner(System.in);
//            System.out.println("Enter the bSal:");
//            int bSal = obj.nextInt(); // Exception_for non int
//            float totalSal = bSal+(0.93F * bSal) + (0.63F * bSal);
//            if(bSal<12000) // Exception Condition
//            {
//                Demo_Exception2 ob = new Demo_Exception2("Invalid bSal");
//            }
//            System.out.println("Bsal ="+bSal);
//            System.out.println("TotSal = :"+totalSal);
//        }
//        catch(InputMismatchException ime)
//        {
//            System.out.println("bSal; must be only integer value");
//        }
//        catch(Demo_Exception2 d_e2)
//        {
//            System.out.println(d_e2.getMessage());
//
//        }
//    }
//}
