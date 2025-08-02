
// Insert element in array by using taking user input
package Arrays;
import java.util.Scanner;
import java.util.Arrays;
public class ArrayDemo
{
    public static void main(String args [])
    {
        Scanner obj = new Scanner(System.in);
        int arr[] = new int[5];
        System.out.println("Enter elements of the array");
        for(int i=0;i<5;i++)
        {
            System.out.println("Enter value for arr["+i+"] -");
            arr[i] = obj.nextInt();
        }
        System.out.println("Content of Array");
        for(int i=0;i<5;i++)
        {
            System.out.println("Value of arr["+i+"] is" +arr[i]);
        }

    }

}
