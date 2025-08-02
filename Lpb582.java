// Create a function that returns true if each pair od adjacent numbers in an array shares at least
// one digit and false otherwise.
// input ----> Array size and array elements
// dcon -----> no
// output ---->True or False.
import java.util.Scanner;
public class Lpb582
{
    static boolean contains(int key , int n)
    {
        while(n!=0)
        {
            if(n%10==key)
                return true;
            n=n/10;
        }
        return false;
    }
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n =obj.nextInt();
        int i,x,c;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        c=0;
        for(i=0;i<n-1;i++)
        {
            x=a[i];
            while(x!=0)
            {
                if(contains(x%10,a[i+1]) == true)
                {
                    c++;
                    break;
                }
                x=x/10;
            }
        }
        System.out.println(c=n-1);
    }
}
