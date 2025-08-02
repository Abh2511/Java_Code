//Implement a program to create an array with n eleemts by taking multiples of m
// input -----> m and n
// condition -----> size ot the array must be n
// o/p ----> return an array with n elements which contains multiples of m

import java.util.Scanner;
import java.util.Arrays;
public class Lpb461
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int m = obj.nextInt();
        int n = obj.nextInt();
        int i;
        for(i=1;i<=10;i++)
            System.out.print((m*i) +" ");

    }
}
