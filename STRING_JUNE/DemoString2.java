package STRING_JUNE;
import java.util.Scanner;
public class DemoString2
{
    public static void main(String args[])
    {
        System.out.println("Enter a String ");
        Scanner obj = new Scanner(System.in);
        String str = obj.nextLine().toLowerCase();
        int len = str.length();
        int count =0;
    for(int i = 0;i<=len-1;i++) {
        char ch = str.charAt(i);
        switch (ch) {
            case 'a': count++;
                break;
            case 'e': count++;
                break;
            case 'i': count++;
                break;
            case 'o': count++;
                break;
            case 'u': count++;
                break;
        } // end of switch
    } // end of loop
        System.out.println("Number of vowels is : "+count) ;
    }
}
