package JAVA_SUMMER_2025;
import java.util.Scanner;
public class HackerRank5
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter an integer :");
        int N = obj.nextInt();
        for(int i=0;i<=11;i++)
        {
            int result  = N*i;
            System.out.println(N + "*" +i+"="+result);
        }
    }
}
