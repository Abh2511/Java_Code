package STRING;
import javax.swing.*;
import java.util.Scanner;
public class DemoString6
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner (System.in);
        System.out.println("Enter the String 1:");
        String s1 = obj.nextLine();
        System.out.println("Enter the String 1:");
        String s2 = obj.nextLine();
        System.out.println("=====equals()===");
        boolean k = s1.equals(s2);
        if(k)
            {
                System.out.println("Strings are equal...");
            }
        else
        {
                 System.out.println("String are not equal ...");
        }
        System.out.println("===CompareTo()===");
        //boolean k = s1.equalsIgnoreCase(s2);
        int z = s1.compareTo(s2);
        if(z==0)
        {
            System.out.println("Strings are equal ");
        }
        else
        {
            System.out.println("Strings are not equal...");
        }
        }

    }

