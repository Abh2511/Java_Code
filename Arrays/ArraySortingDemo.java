package Arrays;
import java.util.*;
public class ArraySortingDemo
{
    public static void main(String[] args)
    {
        int arr[] = new int[5];
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the elements of the array");
        for(int i=0;i<5;i++)
        {
            arr[i] = obj.nextInt();
        }
       System.out.println("Unsorted Order of the array");
        for(int i=0;i<5;i++)
        {
            System.out.println(arr[i] +" ");
        }
         // SORTING PROCEDURE
        for(int i=0;i<5;i++)
        {
            for(int j=i+1;j<5;j++)
            {
                if(arr[i] < arr[j])
                {
                    int t = arr[i];
                    arr[i] = arr[j];
                    arr[j] =t;
                }
            }

        }
        System.out.println("Sorted order of the array (Decreasing Order)");
        for(int i=0;i<5;i++)
        {
            System.out.println(arr[i] + " ");
        }
    }
}
