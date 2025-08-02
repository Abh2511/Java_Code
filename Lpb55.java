import java.util.Scanner;
public class Lpb55
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int a[] = new int[10];
        int i,d,c=0;
        while(n!=0)
        {
            d=n%10;
            a[d]++;
            n=n/10;
        }
        for(i=0;i<10;i++)
        {
            if(a[i]>=2)
                c++;
        }
        System.out.println((c!=0) ? c:-1);
    }
}
