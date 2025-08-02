package JAVA_SUMMER_2025;
import java.util.Scanner;
public class ASDF        //video No: 2/7/22;
{
    public static void main(String args[])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the value of v1 = ");
        int v1 = obj.nextInt();
        System.out.println("Enter the value of v2 = ");
        int v2 = obj.nextInt();
        System.out.println("Enter the value of v3 = ");
        int v3 = obj.nextInt();
        if(v1 > v2)
        {
            System.out.println("V1 is gretest");
        }
        else if(v2>v1)
        {
            System.out.println("V2 is greter than v1");
        }
        if(v3>v1)
        {
            System.out.println("v3 is greatest among the v2 and v3");
        }
        else{
            System.out.println("Invalid choice");
        }
    }
}
