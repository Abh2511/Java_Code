package JAVA_LINKEDEN_PRACTICE;
import java.util.Scanner;
public class ReverseNumber
{
    public static void main(String[] args)
    {
        Scanner obj  = new Scanner(System.in);
        int no,rev=0,r,a;
        System.out.println("Enter any Number");
        no = obj.nextInt();
        a = no;
        while(no>0)
        {
            r = no%10;
            rev = rev*10+r;
            no = no/10;
        }
        System.out.println("Reverse =  "+rev);

    }
}
