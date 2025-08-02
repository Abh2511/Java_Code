// Convert Array to Matrix;
// Implement a program that convert array to Matrix.
// Input --->  An array size of element
// Con ---> elemnet count should be 1 4 9 16 25 and so on.
// Output ----> Matrix
import java.util.Scanner;
public class Lpb602
{
    public static void main(String [] args)
    {

        Scanner obj = new Scanner(System.in);
        int i , j ,k=0,n,m;
        n = obj.nextInt();
        int a[] = new int[n];
        for(i=0;i<n;i++)
            a[i] = obj.nextInt();
        m = (int) Math.sqrt(n);
        for(i=0;i<m;i++)
        {
            for(j=0;j<m;j++)
            {
                System.out.print(a[k++]+" ");
            }
            System.out.println( );
        }

        

    }



}
