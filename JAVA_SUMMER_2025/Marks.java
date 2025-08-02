package JAVA_SUMMER_2025;
import java.util.Scanner;
public class Marks
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the marks of subject 1 = ");
        int n1 = obj.nextInt();
        System.out.print("Enter the marks of subject 2 = ");
        int n2 = obj.nextInt();
        System.out.print("Enter the marks of subject 3 = ");
        int n3 = obj.nextInt();
        System.out.print("Enter the marks of subject 4 =");
        int n4 = obj.nextInt();
        System.out.print("Enter the marks of subject 5 = ");
        int n5 = obj.nextInt();
        int A = n1+n2+n3+n4+n5;
        float Percentage  = (float)A/5;

        System.out.println("Percentage");

    }
}
