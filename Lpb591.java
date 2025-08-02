// update Every  element
// Implement a program to update every array element with multiplication of previous and next numbers in array.
// input ===> size and array elements
// con====> no
// output ----> update array

import java.util.Scanner;
public class Lpb591
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner (System.in);
        int n = obj.nextInt(),i;
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i]=obj.nextInt();
        System.out.println(a[1]+" ");
        for(i=1;i<n-1;i++)
            System.out.println(a[i-1]*a[i+1]+" ");
        System.out.println(a[n-2]);
    }
}
