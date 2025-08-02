import java.util.Scanner;
public class Lpb553
{
    static boolean ispali(int n)
    {
        int r=0,d,t=n;
        while(n!=0)
        {
            d=n%10;
            r=r*10+d;
            n=n/10;
        }
        return r==t;
    }
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        while(true)
        {
            if(ispali(n))
            {
                System.out.println(n);
                break;
            }
            n++;
        }

    }
}
