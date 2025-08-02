package Arrays;
import java.util.Scanner;
public class DeleteElementDemo
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        int arr [] = new int[20];
        int n;
        int position;
        System.out.println("Enter number of elements in array ");
        n = obj.nextInt();
        System.out.println("Enter "+n+" elements");
        for(int i=0 ;i<n;i++)
        {
            arr[i] = obj.nextInt();
        }
        System.out.println("Content of array ");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i] +" ");
        }
        System.out.println("Enter the position where you want to delete the element");
        position = obj.nextInt();
        if(position >= n+1)
        {
            System.out.println("Deletion Error :Invalid position");
        }
        else
        {
            for(int i = position-1;i<n-1;i++)
            {
                arr[i] = arr[i+1];
            }
        }
        System.out.println("Array after deletion of the element ");
        for(int i=0;i<n-1;i++)
        {
            System.out.println(arr[i] + " ");
        }
    }
}
