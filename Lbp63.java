// Given  an array of size n , write a function to rearrange the numbers of the array in such that even and odd
// numbers are arranged alternatevely in increasing order.
// Input ----> array size n and elements
// con ---> no
// output ----> updated array.

import java.util.Scanner;
import java.util.Arrays;
public class Lbp63
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int i,j,k;
        int n = obj.nextInt();
        int a[] = new int[n];
        int b[] = new int[n/2];
        int c[] = new int[n/2];
        for(i=0;i<n;i++)
            a[i]= obj.nextInt();
        Arrays.sort(a);
        j=0;
        k=0;
        for(i=0;i<n;i++)
        {
            if(a[i]%2==0)
                b[j++]=a[i];
            else
                c[k++] = a[i];
        }
        i=0;
        while(i<n/2)
        {
            System.out.print(b[i]+" "+c[i]+" ");
            i++;
        }

    }

}
