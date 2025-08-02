import java.util.Scanner;
public class Lpb504
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        System.out.println(s.matches("[a-fA-Z_] [a-fA-Z0-9_] + "));
    }

}
