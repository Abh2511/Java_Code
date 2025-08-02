import java.util.Scanner;
public class Lpb562
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int i,j,c=0;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        for(i=0;i<n;i++)
        {
            for(j=1;j<=a[i];j++)
            {
                if(j*j==a[i])
                    c++;
            }
        }
        System.out.println(c);
    }
}
