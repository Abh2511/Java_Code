import java.util.Scanner;
import java.lang.Math;
public class DemoStaticImport
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the value = ");
        double value = obj.nextDouble();
        double result = Math.sqrt(value);
        System.out.println("SQRT OF"+value+"is = " +result);
    }

}
