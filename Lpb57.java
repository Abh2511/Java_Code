// Index Filtering.
import java.util.Scanner;
public class Lpb57
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        String s = obj.nextLine();
        int n = obj.nextInt(),i;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        for(i=0;i<n;i++)
            System.out.print(s.charAt(a[i]));
    }
}
