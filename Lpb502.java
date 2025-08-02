import java.util.Scanner;
public class Lpb502
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        int b = obj.nextInt();
        System.out.println(((int)Math.pow(a,b)) % 10);

    }
}
