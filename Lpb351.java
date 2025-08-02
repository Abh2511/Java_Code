import java.util.Scanner;
public class Lpb351
{
    public static void main(String [] args)
    {
        int i;
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        for(i = 0; i<s.length(); i++)
        {
            System.out.println((char)(s.charAt(i)+1));
        }
    }

}
