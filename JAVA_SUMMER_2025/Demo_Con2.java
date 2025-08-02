package JAVA_SUMMER_2025;
import java.util.Scanner;
class CTest2              //Sub class
{
    CTest2(int x) // Con_with_Parameter
    {
        System.out.println("===CTest2(x)===");
        System.out.println("The value x:"+x);
    }
    void dis(int y) // Instance method with parameter
    {
        System.out.println("===dis(y)===");
        System.out.println("The value y:"+y);
    }
}
public class Demo_Con2  // main class
{
    public static void main(String args [])
    {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the value of x:");
        int x = s.nextInt();
        System.out.println("Enter the value of y:");
        int y = s.nextInt();
        CTest2 ob1 = new CTest2(x); // Con_Call
        ob1.dis(y); // method call
    }

}
