package JAVA_17_Application;
import java.util.*;
public class DemoRecord
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        try(obj;)
        {
            try
            {
                System.out.println("Enter hAccNo:");
                long hAccNo = obj.nextLong();
                System.out.println("Enter bAccNo:");
                long bAccNo = obj.nextLong();
                System.out.println("Enter amt:");
                float amt = obj.nextFloat();
                TransLog ob = new TransLog(hAccNo,bAccNo,amt);
                System.out.println("=====LogDetails =====");
                System.out.println("HAccNo:" +ob.bAccNo());
                System.out.println("BAccNo:" +ob.bAccNo());
                System.out.println("HAccNo:"+ob.amt());
            }
            catch(IllegalArgumentException iae)
            {
                System.out.println(iae.getMessage());
            }
            catch(InputMismatchException ime)
            {
                System.out.println("Enter only Numeric Value");
            }


        } // try with resource

    }
}
