import java.util.Scanner;
public class Lpb552
{
    static boolean isprime(int n)
    {
        int f=0;
        for(int i=1;i<=n;i++)
        {
            if(n%i==0)
                f++;
        }
        return f==2;
    }

    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n1 = obj.nextInt();
        int n2 = obj.nextInt();
        int s1,s2;
        while(true)
        {
            if(isprime(n1))
            {
                s1=n1;
                break;
            }
            n1++;
        }
        while(true)
        {
            if(isprime(n2))
            {
                s2=n2;
                break;
            }
            n2--;
        }
        System.out.println(s1+s2);
    }

}
