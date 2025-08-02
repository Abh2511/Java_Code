import java.util.Scanner;
public class Lbp64_2
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int a1 = obj.nextInt();
        int a2 = obj.nextInt();
        int b1 = obj.nextInt();
        int b2 = obj.nextInt();
        int c1 = obj.nextInt();
        int c2 = obj.nextInt();
        int a = a1-a2;
        int b=  b1-b2;
        int c = c1-c2;
        System.out.println((a>b&&a>c)?a:(b>c)?b:c);
    }


}
