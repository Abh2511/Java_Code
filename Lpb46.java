import java.util.Scanner;
import java.util.Arrays;
public class Lpb46
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int a[] = new int[n];
        int i,j;
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        Arrays.sort(a);
        i=0;
        j=n-1;
        while(i<=j)
        {
            System.out.print(a[i]+" "+a[j]+" ");
            i++;
            j--;
        }
    }
}
