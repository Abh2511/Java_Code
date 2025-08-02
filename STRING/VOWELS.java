package STRING;
//WAP TO READ A STRING AND DISPLAY THE COUNT OF VOWELS.
import java.util.Scanner;
public class VOWELS
{
    public static void main(String args [ ])
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter a String = ");
        String str = obj.nextLine();
        int Count = 0;
        int len = str.length();
        for(int i=0;i<=len-1;i++)
        {
            char ch = str.charAt(i);
            switch(ch)
            {
                case'a':
                case'A':
                    System.out.println(ch+" ");
                    Count++;
                    break;
                case'e':
                case'E':
                    System.out.println(ch+" ");
                    Count++;
                    break;
                case'i':
                case'I':
                    System.out.println(ch+" ");
                    Count++;
                    break;
                case'o':
                case'O':
                    System.out.println(ch+" ");
                    Count++;
                    break;
                case'u':
                case'U':
                    System.out.println(ch+" ");
                    Count++;
                    break;
            } // end of switch();
        }
    }
}
