

import java.util.Scanner;
public class Lpb561
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int i,a[];
        a= new int[n];
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        for(i=0;i<n;i++)
        {
            if(a[i]%2==0)
                System.out.print(a[i]+"");
        }
        for(i=0;i<n;i++)
        {
            if(a[i]%2!=0)
                System.out.println(a[i]+" ");
        }
    }

}
