package JAVA_SUMMER_2025;
import java.util.Scanner;
public class FourteenMay
{
    public static void main(String args [])
    {

        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the UserName=");
        String N = obj.nextLine();
        System.out.println("Enter the Age");
        int A  = obj.nextInt();
        System.out.println("Enter the phoneNo :");
        long s = obj.nextLong();
        System.out.println("====User Details =====");
        System.out.println("UserName"+N);
        System.out.println("Age"+A);
        System.out.println("phoneNo"+s);

    }


}
