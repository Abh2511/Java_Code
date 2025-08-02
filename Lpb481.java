// A company transfer encrypted code to one of its clients . The code needed to be decrypted so that it can be
// used for accesssing all the required information.The code can be encrypted interchanging each consecutive to be interchanged
//with then that single digit must be left as it is
import java.util.Scanner;
public class Lpb481
{
    public static void main ( String [] args)
    {
        Scanner obj =  new Scanner(System.in);
        int i, n = obj.nextInt();
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        if(n%2==0)
        {
            for(i=0;i<n;i=i+2)
                System.out.print(a[i+1]+" "+a[i]+" ");
        }
        else
        {
            for(i=0;i<n-1;i=i+2)
                System.out.print(a[i+1]+" "+a[i]+" ");
            System.out.print(a[i]);
        }
    }
}
