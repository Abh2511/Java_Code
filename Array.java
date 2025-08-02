import java.util.Scanner;
import java.util.Arrays;
public class Array
{
    public static void main(String [] args)
    {
        Scanner obj = new Scanner(System.in);
        int a[] = new int[5];
        int i;
        System.out.println("Enter the elements of arrays");
        for(i=0;i<5;i++)
        {
            a[i] = obj.nextInt();
        }
        System.out.println("Content of Arrays ");
        for(i=0;i<5;i++)
        {
            System.out.println(a[i]);

        }
        System.out.println("Content of arrays in reverse order");
        for(i=4;i>=0;i--)
        {
            System.out.println(a[i]);
        }

    }
}
