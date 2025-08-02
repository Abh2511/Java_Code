package Arrays;
import java.util.*;
import java.util.Arrays;
public class ArrayREv
{
    // REVERSE OF ARRAY.
    public static void main(String args [])
    {
        int arr[] = new int [5];
        int i;
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter Elements of an array");
        for( i=0;i<5;i++)
        {
            arr[i] = obj.nextInt();
        }
        System.out.println("Content of Array");
        for(i=0;i<5;i++)
        {
            System.out.println(arr[i]);
        }
        System.out.println("Elements of array in fucking reverse order");
        for(i=4;i>=0;i--)
        {
            System.out.println(arr[i]);

        }

    }

}
