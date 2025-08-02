package INTERFACE;
import java.util.*;
import INTERFACE.*;
public class DemoInterface2
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the value1:");
        int v1 = obj.nextInt();
        System.out.println("Enter the value2:");
        int v2 = obj.nextInt();
        System.out.println("===CHOICE===");
        System.out.println("===CHOICE===");
        System.out.println("\t1.GreaterValue" + "n\t2.SmallerValue");
        System.out.println("Enter the Choice:");
        switch(obj.nextInt())
        {
            case 1:
                GreaterValue gv  = new GreaterValue();
                int r1 = gv.compareTo(v1,v2);
                System.out.println("Greater Value:"+r1);
                break;
            case 2:
                SmallerValue sm = new SmallerValue();
                int r2 = sm.compareTo(v1,v2);
                System.out.println("SmallerValue:"+r2);
                break;
            default:
                System.out.println("Invalid Choice...");
        }
    }
}
