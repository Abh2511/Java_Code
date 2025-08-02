// Implement a program to read a prime number upto n seperated by commas.
// input ---> a number from the user.
// con --->NO
// output ---> comma seperated prime  numbers.


import java.util.Scanner;
public class Lbp62_2 {
    static boolean isprime(int n)
    {
        int f=0,i;
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
                f++;
        }
        return f==2;
    }
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        for(int i=2;i<=n;i++)
        {
            if(isprime(i))
                System.out.print(i+" ");
        }
    }
}
