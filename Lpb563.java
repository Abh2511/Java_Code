import java.util.Scanner;
import java.util.Arrays;
public class Lpb563
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int i,n=obj.nextInt(),k=obj.nextInt();
        int a[] = new int [n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();

        Arrays.sort(a);
        System.out.print(a[k-1]);
    }
}
