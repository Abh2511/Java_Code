
import java.util.Scanner;
public class Lpb59
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n,a[],i,j,t;
        n=obj.nextInt();
        a=new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        for(i=0;i<n;i++)
        {
            t=0;
            for(j=0;j<n;j++)
            {
                if(i!=j && a[i]==a[j])
                    t++;
            }
            if(t==0)
                System.out.println(a[i]);
        }
    }
}
