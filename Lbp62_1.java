// Bequtify
import java.util.Scanner;
public class Lbp62_1
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        for(int i=0;i<s.length();i++)
        {
            System.out.println(s.charAt(i)-97);
        }
    }

}
