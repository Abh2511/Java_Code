package Arrays;

import java.util.Scanner;

public class COUNT_OCCURENCE_DEMO
{
    public static void main(String[] args)
    {
        try
        {
            int arr[] = {10, 12, 10, 22, 10, 22, 100, 10, 22, 33,};
            int n;
            int count = 0;
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter a number you want to search ");
            n = obj.nextInt();
            for (int i = 0; i < 10; i++)
            {
                if (n == arr[i])
                {
                    count++;
                }
                else
                {
                System.out.println("The number you are entered isn't found in the array");
                break;
                }

            }
            System.out.println("Contents of the array is");
            for (int i = 0; i < 10; i++) {
                System.out.println(arr[i] + " ");
            }
            System.out.println("Number of occurence of " + n + "in the array is " + count + " times");
        }
        catch (ArrayIndexOutOfBoundsException aiob)
        {
          //  System.out.println("The enterd number is not found in the array");
        }
    }
}
