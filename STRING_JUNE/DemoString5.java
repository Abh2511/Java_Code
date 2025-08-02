package STRING_JUNE;
import java.util.*;
public class DemoString5
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the String=");
        String str =obj.nextLine();
        int len = str.length();
        for(int i= 0 ; i<=len-1;i++)
        {
            char ch = str.charAt(i); // char by index
            int k = (int)ch ;//Convert char into ASCII.
            if(k>=48 && k<=57)
            {
                System.out.print(ch+" ");
            }
        }
    }
}
