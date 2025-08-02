package JAVA_LINKEDEN_PRACTICE;
import java.util.Scanner;
public class ReverseString
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a String");
        String str = obj.nextLine();
     //   String obj =str.length();
        int length = str.length();
        char ch;
        String nstr = " ";
        for(int i=0;i<str.length();i++)
        {
            ch = str.charAt(i);
            nstr = ch + nstr;
        }
        System.out.println("REVERSED STRING = " +nstr);
        System.out.println("THE LENGTH OF THE STRING IS = " +length);
    }
}
