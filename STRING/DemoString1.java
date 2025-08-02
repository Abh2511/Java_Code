package STRING;
import java.util.Scanner;
public class DemoString1
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the String");
        String str = obj.nextLine();
        System.out.println("Str:"+str.toString());
        int len = str.length();
        System.out.println("length of str:"+len);
        System.out.println("====Display String based on index====");
        for(int i=0;i<=len-1;i++)
        {
            char ch = str.charAt(i);
            System.out.println(ch+" ");
        }
        System.out.println("===Display String in reverse order ====");
        for(int i = len-1;i>=0;i--)
        {
            char ch = str.charAt(i);
            System.out.println(ch+" ");
        }


    }
}
