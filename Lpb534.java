// Implement a program to calculate a number which is divisible by  5 and 7.

import java.util.*;
public class Lpb534 {
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        for(int i=0;i<=n;i++)
        {
            if(i%5==0 || i%7==0)
            {
                System.out.printf(i+" ");
            }
        }
    }
}
