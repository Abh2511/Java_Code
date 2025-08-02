package Arrays;
import java.util.*;
public class ArraySorting
{
    public static void main(String[] args)
    {
        int i,j;
        int a[] = new int[5];
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the 5 elements of the array");
        for(i=1;i<5;i++)
        {
            a[i] = obj.nextInt();
        }
        System.out.println("Unsorted Order of the array ");
        for(i=0;i<5;i++)
        {
            System.out.print(a[i]+ "");
        }
        // Sorting Procedure
        for(i=0;i<5;i++)
        {
            for(j=1+1;j<5;j++)
            {
                if(a[i]>a[j])
                {
                    int t = a[i];
                    a[i]=a[j];
                    a[j] = t;
                }
            }
        }
        System.out.println("Sorted Order of the array(INCREASING_ORDER)");
        for(i=0;i<5;i++)
        {
            System.out.print(a[i]+" ");
        }
    }
}
