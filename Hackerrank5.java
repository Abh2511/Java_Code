
import java.util.Scanner;
public class Hackerrank5
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("================================");
        for(int i=0;i<3;i++){
            String s1=obj.nextLine();
            int x=obj.nextInt();
            System.out.printf("%-15s1%03d%n", s1, x);
        }
        System.out.println("================================");

    }
}
