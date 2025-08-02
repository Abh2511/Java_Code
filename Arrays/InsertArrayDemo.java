package Arrays;
import java.util.Scanner;
public class InsertArrayDemo
{
    public static void main(String[] args)
    {
        int arr[] = new int[50];
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the array size");
        int n = obj.nextInt();
        System.out.println("Enter" +n+ "array element :");
        for(int i=0;i<n;i++)
        {
            arr[i] = obj.nextInt();
        }
        System.out.println("Content of the array");
        for(int i=0;i<n;i++)
        {
            System.out.println(arr[i]+" ");
        }
        System.out.println("Enter a position where you want to insert a new element");
        int position = obj.nextInt();
        System.out.println("Enter a Value");
        int value = obj.nextInt();
        // shifting the element from (position to n) to right
        for(int i= n-1;i>=position-1;i--)
        {
            arr[i+1] = arr[i];
        }
        arr[position -1] = value; //Inserting the new value
        for(int i=0;i<=n;i++)
        {
            System.out.println(arr[i] +" ");
        }

    }
}
