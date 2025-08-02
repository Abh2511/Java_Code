package STRING;
import java.util.Scanner;
public class ReverseString
{
    public static void main (String args [])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a String");
        String input = obj.nextLine();
        int len = input.length();
        System.out.println("The length of a String ="+len);
        System.out.println("Reversed A String=");
        for(int i =input.length()-1;i>=0;i--)
        {
            System.out.print(input.charAt(i));
        }
    }
}
