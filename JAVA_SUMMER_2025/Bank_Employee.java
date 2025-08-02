package JAVA_SUMMER_2025;
import java.util.Scanner;
public class Bank_Employee
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the Name of Account Holder");
        String s  = obj.nextLine();
        System.out.println("Enter the bank account number");
        long a = obj.nextLong();
        System.out.println("Enter the total amount of bank holder've in his account");
        float c = obj.nextFloat();
        System.out.println("====Bank User Details=====");
        System.out.println("Account Holder"+s);
        System.out.println("bank account number"+a);
        System.out.println("amount in his account"+c);

    }

}
