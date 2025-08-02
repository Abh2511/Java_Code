package Arrays;

import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;
public class MinMax
{
    public static void main(String[] args) {
        int arr[] = new int[10];
        int i;
        int min,max;
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the elements of the array");
        for(i=0;i<10;i++)
        {
            arr[i] = obj.nextInt();
        }
        max = arr[0];
        min = arr[0];
        for(i=1;i<10;i++)
        {
            if(max<arr[i])
            {
                max = arr[i];
            }
            if(min>arr[i])
            {
                min = arr[i];
            }
        }
        System.out.println("The largest (MAX) element is of the array " +max);
        System.out.println("The Smalles (MIN) element is of the array " +min);
    }


}
