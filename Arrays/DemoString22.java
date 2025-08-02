package Arrays;
import java.util.Scanner;
public class DemoString22
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a fucking String");
        String str = obj.nextLine();
        int len = str.length();
        StringBuffer ob = new StringBuffer();
        for(int i=0;i<=len-1;i++)
        {
            char ch = str.charAt(i);
            switch(ch)
            {
                case'A':
                case'a':
                    break;
                case'E':
                case'e':
                    break;
                case'I':
                case'i':
                    break;
                case'O':
                case'o':
                    break;
                case'U':
                case'u':
                    break;
                default:
                    ob.append(ch);
            } // end of loop
        } // end of switch
        System.out.println("String without Vowels:"+ob.toString());
    }

}
